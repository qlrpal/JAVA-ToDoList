import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;

public class GradenFrame extends JFrame {
    Container gframe = getContentPane();
    String id;
    int score;
    JPanel topbar;
    JPanel center;
    int level = 0;
    int xpos = 0;
    int ypos = 0;
    int width, height;
    JLabel img = new JLabel();
    JLabel character = new JLabel();
    JLabel jlevel = new JLabel();
    boolean onetwo = false;
    ImageIcon back = new ImageIcon("img/mygraden.png");
    ImageIcon charimg = new ImageIcon("img/char.png");
    ImageIcon[] levelimg = new ImageIcon[5];
    String[] filename = {"img/seed.png","img/ssak.png","img/smalltree.png","img/tree.png","img/worldtree.png"};




    public GradenFrame(String id, int score) {
        super(id+"의 정원");
        this.id = id;
        this.score = score;
        this.setSize(600,600);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        initLayout();


        if (score<10){
            level = 0;
        } else if (score < 20){
            level = 1;
        } else if (score <30){
            level = 2;
        } else if (score < 40){
            level = 3;
        } else if (score >= 40){
            level = 4;
        }
        this.xpos = (this.getWidth() - width) / 2;
        this.ypos = (this.getHeight() - height) / 2;

        this.setVisible(true);


        img.setLocation(xpos, ypos-80);
        character.setLocation((center.getWidth()-charimg.getIconWidth())/2,(center.getHeight()-charimg.getIconHeight())/2+20);
        jlevel.setLocation((center.getWidth()-levelimg[0].getIconWidth())/2,(center.getHeight()-levelimg[0].getIconHeight())/2);

        center.setFocusable(true);
        center.requestFocusInWindow();

    }

    private void initLayout() {
        createTopbar();
        center = new JPanel(null);
        center.setBackground(Color.BLACK);
        img.setIcon(back);
        character.setIcon(charimg);
        for (int i = 0; i < 5; i++) {
            ImageIcon rawIcon = new ImageIcon(filename[i]);
            // 500x500 크기에 맞게 이미지 축소
            Image scaled = rawIcon.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH);
            levelimg[i] = new ImageIcon(scaled);
        }
        this.width = back.getIconWidth();
        this.height = back.getIconHeight();

        jlevel.setSize(500,500);
        jlevel.setVisible(false);



        img.setSize(width,height);
        character.setSize(charimg.getIconWidth(), charimg.getIconHeight());
        center.add(jlevel);
        center.add(character);
        center.add(img);
        center.addKeyListener(new MyKeyListner());
        gframe.add(center,"Center");

    }

    private void createTopbar() {
        topbar = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
        topbar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, Color.WHITE), // 바깥쪽: 아래 3px 흰색 선
                BorderFactory.createEmptyBorder(12, 15, 10, 15)           // 안쪽: 상하 10, 좌우 15 여백
        ));
        topbar.setPreferredSize(new Dimension(0,50));
        topbar.setBackground(new Color(24, 47, 67));
        String str = Integer.toString(score);
        JLabel point = new JLabel("점수 : "+str+"점");
        this.topbar.add(point);
        point.setForeground(Color.WHITE); // 흰색 글씨
        point.setFont(point.getFont().deriveFont(Font.BOLD, 16f));
        gframe.add(topbar,"North");
    }


    public static ImageIcon flipHorizontal(ImageIcon icon) {// 이미지 반전 시키는 함수 가져옴
        Image img = icon.getImage();
        int w = icon.getIconWidth();
        int h = icon.getIconHeight();

        // 투명 배경(ARGB)을 유지하는 빈 도화지 생성
        BufferedImage flipped = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = flipped.createGraphics();

        // 가로 시작점을 w로 잡고 너비를 -w로 그리면 좌우 반전됨
        g2d.drawImage(img, w, 0, -w, h, null);
        g2d.dispose();

        return new ImageIcon(flipped);
    }

    class MyKeyListner extends KeyAdapter{

        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()){
                case KeyEvent.VK_LEFT -> {

                    if (xpos <= -10){
                        xpos += 10;
                        onetwo = !onetwo;
                    }
                }
                case KeyEvent.VK_RIGHT -> {

                    if (xpos >= center.getWidth()-img.getWidth()+10){
                        xpos -= 10;
                        onetwo = !onetwo;}

                }
                case KeyEvent.VK_UP -> {

                    if (ypos <= -30){
                        ypos += 10;
                        onetwo = !onetwo;

                    }
                }
                case KeyEvent.VK_DOWN -> {

                    if(ypos >= center.getHeight()-img.getHeight()+90) {
                        ypos -=10;
                        onetwo = !onetwo;
                    }
                }
            }
            if ((xpos <= -90)&&(xpos >= center.getWidth()-img.getWidth()+90)&&(ypos >= -80)){
                character.setVisible(false);
                img.setVisible(false);
                jlevel.setVisible(true);
                if(level == 0){
                    jlevel.setIcon(levelimg[0]);
                }
                else if (level == 1){
                    jlevel.setIcon(levelimg[1]);
                }else if (level == 2){
                    jlevel.setIcon(levelimg[2]);

                }else if (level == 3){
                    jlevel.setIcon(levelimg[3]);

                }else if (level == 4){
                    jlevel.setIcon(levelimg[4]);

                }else {
                    character.setVisible(false);
                    img.setVisible(false);
                    jlevel.setVisible(false);
                }
            }else {
                character.setVisible(true);
                img.setVisible(true);
                jlevel.setVisible(false);
            }
            if (onetwo){
                character.setIcon(flipHorizontal(charimg));
            }else {
                character.setIcon(charimg);
            }
            img.setLocation(xpos,ypos-80);
        }
    }
}


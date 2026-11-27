package view;
import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
public class ImagePanel extends JPanel {
    private Image image;
    public ImagePanel(String imagePath) {
        URL imgUrl = getClass().getResource("/images/banner.png");
        if(imgUrl != null) {
            image = new ImageIcon(imgUrl).getImage();
        } else {
            System.out.println("Image not found at: /images/banner.png");
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        System.out.println("Panel Width = " + getWidth());
        System.out.println("Panel Height = " + getHeight());
        if(image != null) {
            g.drawImage(
                    image,
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    this);
        }
    }
}
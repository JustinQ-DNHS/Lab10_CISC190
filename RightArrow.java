
/**
 * Draws a RightArrow in a text-based interface
 *
 * @author Justin Quach
 * @version v1.0
 * @since 12/3/2025
 */
public class RightArrow extends BasicShape implements ArrowInterface
{
    private int tail, width;
    /**
     * Default constructor for RightArrow
     */
    public RightArrow() {
        super();
        tail = 5;
        width = 5;
    }
    /**
     * Constructor for RightArrow
     * @param xAdj Displacement on the x-axis (horizontal)
     * @param yAdj Displacement on the y-axis (vetical)
     * @param tail Length of the tail for arrow
     * @param width Width of the head of the arrow
    */
    public RightArrow(int xAdj, int yAdj, int tail, int width) {
        super(xAdj, yAdj);
        this.tail = tail;
        this.width = (width%2 == 0) ? ++width : width;
    }
    /**
     * Change tail and width dimensions
     * @param newTail New tail length
     * @param newWidth New width size
     */
    public void setArrowDim(int newTail, int newWidth) {
        tail = newTail;
        width = (newWidth%2 == 0) ? ++newWidth : newWidth;
    }
    /**
     * Draw arrow shape including the xAdj displacement
     * Uses drawSpace, drawTail and drawHead methods as helpers
     */
    @Override
    public void drawShape() {
        for (int i = 0; i < width/2; i++) {
            System.out.println(drawSpace(super.getXAdj() + tail) + drawHead(i));
        }
        System.out.println(drawSpace(super.getXAdj()) + drawTail(tail) + drawHead(width/2));
        for (int i = ((width/2) - 1); i > -1; i--) {
            System.out.println(drawSpace(super.getXAdj() + tail) + drawHead(i));
        }
    }
    /**
     * Returns a string amount of spaces equal to input
     * @param spaces Number of spaces to return
     * @return String with spaces equal to input
     */
    private String drawSpace(int spaces) {
        String tmp = "";
        for (int i = 0; i < spaces; i++) {
            tmp += " ";
        }
        return tmp;
    }
    /**
     * Returns a string amount of stars equal to input, used for tail of arrow
     * @param length Number of asterisks to return
     * @return String with number of asterisks equal to input
     */
    private String drawTail(int length) {
        String tmp = "";
        for (int i = 0; i < length; i++) {
            tmp += "*";
        }
        return tmp;
    }
    /**
     * Draws the head of the arrow, throws an IllegalArgumentException when input it less
     * than 0
     * @param row Which row the head is currently creating of shape instance
     * @return A single row of the head of the arrow shape instance
     */
    private String drawHead(int row) {
        if (row < 0) throw new IllegalArgumentException("Negative rows are not possible");
        if (row == 0) return "*";
        return "*" + drawSpace(row - 1) + "*";
    }
}
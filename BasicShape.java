
/**
 * BasicShape abstract class, implements BasicInterface in order to draw a basic shape
 *
 * @author Justin Quach
 * @version v1.0
 * @since 12/3/2025
 */
public abstract class BasicShape implements BasicInterface
{
    private int xAdj;
    private int yAdj;
    /**
     * Default Constructor
     */
    public BasicShape() {
        xAdj = 0;
        yAdj = 0;
    }
    /**
     * Constructor
     * @param xAdj Displacement on the x-axis (horizontal)
     * @param yAdj Displacement on the y-axis (vetical)
     */
    public BasicShape(int xAdj, int yAdj) {
        this.xAdj = xAdj;
        this.yAdj = yAdj;
    }
    /**
     * Setter for xAdj value
     * @param xAdj New xAdj value
    */
    public void setXAdj(int xAdj) {this.xAdj = xAdj;}
    /**
     * Getter for xAdj value
     * @return xAdj value
     */
    public int getXAdj() {return xAdj;}
    /**
     * Setter for yAdj value
     * @param yAdj New yAdj value
     */
    public void setYAdj(int yAdj) {this.yAdj = yAdj;}
    /**
     * Getter for yAdj value
     * @return yAdj value
     */
    public int getYAdj() {return yAdj;}
    /**
     * Basic shape drawer, creates the y-transformation then creates shape using drawShape()
     */
    public void drawShapeOn() {
        for (int i = 0; i < yAdj; i++) {
            System.out.println();
        }
        drawShape();
    }
    /**
     * Abstract method that must be overwritten. Draws actual shape.
     */
    public abstract void drawShape();
}
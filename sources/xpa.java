// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class xpa extends ye9 implements seb {
    public int g3;
    public int h3;
    public int i3;
    public int j3;
    public boolean k3;

    @Override // seb
    public final void b(int[] iArr) {
        if (this.k3) {
            iArr[0] = getPaddingTop() - am.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - am.M(2.0f)) - this.i3;
            iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.j3;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.g3 = i2;
        this.h3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}

// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class vza extends un9 implements apb {
    public int i3;
    public int j3;
    public int k3;
    public int l3;
    public boolean m3;

    @Override // apb
    public final void b(int[] iArr) {
        if (this.m3) {
            iArr[0] = getPaddingTop() - cn.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - cn.M(2.0f)) - this.k3;
            iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.l3;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.i3 = i2;
        this.j3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}

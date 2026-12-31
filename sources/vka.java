// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class vka extends rb9 implements z8b {
    public int i3;
    public int j3;
    public int k3;
    public int l3;
    public boolean m3;

    @Override // z8b
    public final void b(int[] iArr) {
        if (this.m3) {
            iArr[0] = getPaddingTop() - pm.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - pm.M(2.0f)) - this.k3;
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

// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v7c extends jwa {
    public boolean U;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() != 0 || this.U) {
            this.U = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = ij7.d1().getInt("kbd_height", bm.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}

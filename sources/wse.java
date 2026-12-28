// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wse extends zua {
    public boolean a0;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() != 0 || this.a0) {
            this.a0 = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}

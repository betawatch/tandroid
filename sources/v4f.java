// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v4f extends cqa {
    public boolean a0;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() != 0 || this.a0) {
            this.a0 = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}

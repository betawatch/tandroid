// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y4f extends gla {
    public boolean a0;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() != 0 || this.a0) {
            this.a0 = true;
            setPadding(0, 0, 0, 0);
        } else {
            int i3 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        }
        super.onMeasure(i, i2);
    }
}

// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class zw4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final krd d;

    public zw4(int i, krd krdVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = krdVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = ord.q1(this.c, ord.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public zw4(int i) {
        this(i, null);
    }
}

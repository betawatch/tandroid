// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class vl2 extends CharacterStyle {
    public final int a;

    public vl2(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        HashMap hashMap = es8.b;
        int i2 = this.a & es7.d4;
        switch (i2) {
            case 8:
            case 18:
                i2 = 1;
                break;
            case 9:
            case 10:
            case 14:
            case 15:
                i2 = 3;
                break;
            case 11:
            case 13:
                i2 = 7;
                break;
            case 12:
            case 16:
            case 17:
            case 19:
                i2 = 4;
                break;
            case 20:
                i2 = 6;
                break;
            case 21:
                i2 = 2;
                break;
        }
        switch (i2) {
            case 1:
                i = xtb.zl;
                break;
            case 2:
                i = xtb.Al;
                break;
            case 3:
                i = xtb.Bl;
                break;
            case 4:
                i = xtb.Cl;
                break;
            case 5:
                i = xtb.Dl;
                break;
            case 6:
                i = xtb.El;
                break;
            case 7:
                i = xtb.Fl;
                break;
            default:
                i = -1;
                break;
        }
        if (i >= 0) {
            textPaint.setColor(xtb.w0(null, i, false));
        }
    }
}

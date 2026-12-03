// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class wl2 extends CharacterStyle {
    public final int a;

    public wl2(int i) {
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
                i = wtb.zl;
                break;
            case 2:
                i = wtb.Al;
                break;
            case 3:
                i = wtb.Bl;
                break;
            case 4:
                i = wtb.Cl;
                break;
            case 5:
                i = wtb.Dl;
                break;
            case 6:
                i = wtb.El;
                break;
            case 7:
                i = wtb.Fl;
                break;
            default:
                i = -1;
                break;
        }
        if (i >= 0) {
            textPaint.setColor(wtb.w0(null, i, false));
        }
    }
}

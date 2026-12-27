// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class w11 implements h21, m04, ey2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ w11(n04 n04Var, int i, int i2, ab2 ab2Var) {
        this.a = (byte) 2;
        this.b = n04Var;
        this.c = i;
        this.d = i2;
        this.e = ab2Var;
    }

    @Override // m04
    public final void a(String str) {
        n04 n04Var = (n04) this.b;
        ab2 ab2Var = (ab2) this.e;
        Editable text = n04Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof ao) && !(characterStyle instanceof fi9)) {
                    int spanStart = text.getSpanStart(characterStyle);
                    int spanEnd = text.getSpanEnd(characterStyle);
                    text.removeSpan(characterStyle);
                    if (spanStart < i) {
                        text.setSpan(characterStyle, spanStart, i, 33);
                    }
                    if (spanEnd > i2) {
                        text.setSpan(characterStyle, i2, spanEnd, 33);
                    }
                }
            }
        }
        try {
            text.setSpan(n04Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        l04 l04Var = n04Var.X1;
        if (l04Var != null) {
            l04Var.h();
        }
        if (ab2Var != null) {
            ab2Var.run();
        }
    }

    @Override // ey2
    public final void accept(Object obj) {
        gc7 gc7Var = (gc7) this.b;
        Surface surface = (Surface) this.e;
        kw8 kw8Var = (kw8) obj;
        ((ma7) gc7Var.a.get()).getClass();
        if (surface == null) {
            kw8Var.Q(null);
            gc7Var.n = null;
        } else {
            ec7 ec7Var = new ec7(surface, this.c, this.d);
            gc7Var.n = ec7Var;
            kw8Var.Q(ec7Var);
        }
    }

    @Override // h21
    public final void b(g21 g21Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                p21 p21Var = (p21) obj2;
                p21Var.a.j(new z11(p21Var, this.c, obj, this.d, g21Var, (byte) 1), 0L);
                break;
            default:
                p21 p21Var2 = (p21) obj2;
                p21Var2.a.j(new z11(p21Var2, this.c, obj, this.d, g21Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ w11(p21 p21Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = p21Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ w11(gc7 gc7Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = gc7Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

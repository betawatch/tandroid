// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class yn9 implements twb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public yn9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // twb
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                lcd lcdVar = (lcd) obj;
                mcd mcdVar = lcdVar.h;
                if (mcdVar != null) {
                    return mcdVar;
                }
                mcd mcdVar2 = new mcd(lcdVar);
                lcdVar.h = mcdVar2;
                return mcdVar2;
        }
    }

    @Override // twb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // twb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // twb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((mv9) this.c).X;
        }
    }

    @Override // twb
    public final CharSequence getText() {
        switch (this.a) {
            case 0:
                StaticLayout staticLayout = (StaticLayout) this.b;
                if (staticLayout != null) {
                    return staticLayout.getText();
                }
                return null;
            default:
                Layout a = a();
                if (a != null) {
                    return a.getText();
                }
                return null;
        }
    }

    @Override // twb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                mv9 mv9Var = (mv9) this.c;
                return (mv9Var.V - mv9Var.m0) + ((lcd) this.b).b;
        }
    }

    @Override // twb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((mv9) this.c).W + ((lcd) this.b).c;
        }
    }

    public yn9(mv9 mv9Var, lcd lcdVar) {
        this.c = mv9Var;
        this.b = lcdVar;
    }
}

// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wm9 implements zub {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public wm9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // zub
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                mad madVar = (mad) obj;
                nad nadVar = madVar.h;
                if (nadVar != null) {
                    return nadVar;
                }
                nad nadVar2 = new nad(madVar);
                madVar.h = nadVar2;
                return nadVar2;
        }
    }

    @Override // zub
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // zub
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // zub
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((iu9) this.c).X;
        }
    }

    @Override // zub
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

    @Override // zub
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                iu9 iu9Var = (iu9) this.c;
                return (iu9Var.V - iu9Var.m0) + ((mad) this.b).b;
        }
    }

    @Override // zub
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((iu9) this.c).W + ((mad) this.b).c;
        }
    }

    public wm9(iu9 iu9Var, mad madVar) {
        this.c = iu9Var;
        this.b = madVar;
    }
}

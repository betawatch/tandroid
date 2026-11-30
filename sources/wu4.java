// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wu4 extends tu4 {
    public final /* synthetic */ byte l0 = 0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu4(int i, Context context, g63 g63Var, float f, String str) {
        super(i, context, g63Var, null, true, f, false, false);
        this.m0 = str;
    }

    @Override // tu4
    public final void a() {
        switch (this.l0) {
            case 1:
                jeb jebVar = (jeb) this.m0;
                jebVar.N0.setTranslationY(jebVar.n.getMeasuredHeight() - jebVar.N0.g());
                cdb cdbVar = jebVar.r2;
                if (cdbVar != null) {
                    cdbVar.run();
                    jebVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // tu4
    public final void c(boolean z) {
        switch (this.l0) {
            case 1:
                if (((jeb) this.m0).g0 == 0 && z) {
                    gl.d3(new ibb(this, (byte) 5));
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.l0) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= g()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                jeb jebVar = (jeb) this.m0;
                jebVar.M0 = true;
                jebVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // tu4
    public final String getTitle() {
        switch (this.l0) {
            case 0:
                return (String) this.m0;
            default:
                return super.getTitle();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.l0) {
            case 1:
                super.setTranslationY(f);
                jeb jebVar = (jeb) this.m0;
                if (jebVar.l2) {
                    float i = Utilities.i(1.0f - (f / (jebVar.n.getMeasuredHeight() - jebVar.N0.g())), 1.0f, 0.0f);
                    jebVar.r.b(gl.M(-32.0f) * i);
                    jebVar.r.setAlpha(1.0f - (0.6f * i));
                    jebVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu4(jeb jebVar, int i, Context context, g63 g63Var, hp6 hp6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, g63Var, hp6Var, z, 1.39f, z2, z3);
        this.m0 = jebVar;
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zw4 extends rw4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(int i, Context context, w73 w73Var, float f, String str) {
        super(i, context, w73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // rw4
    public final void a() {
        switch (this.n0) {
            case 1:
                nhb nhbVar = (nhb) this.o0;
                nhbVar.N0.setTranslationY(nhbVar.n.getMeasuredHeight() - nhbVar.N0.h());
                zfb zfbVar = nhbVar.r2;
                if (zfbVar != null) {
                    zfbVar.run();
                    nhbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // rw4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((nhb) this.o0).g0 == 0 && z) {
                    ol.d3(new ncb(this, (byte) 8));
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.n0) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= h()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                nhb nhbVar = (nhb) this.o0;
                nhbVar.M0 = true;
                nhbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // rw4
    public final String getTitle() {
        switch (this.n0) {
            case 0:
                return (String) this.o0;
            default:
                return super.getTitle();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.n0) {
            case 1:
                super.setTranslationY(f);
                nhb nhbVar = (nhb) this.o0;
                if (nhbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (nhbVar.n.getMeasuredHeight() - nhbVar.N0.h())), 1.0f, 0.0f);
                    nhbVar.r.b(ol.M(-32.0f) * i);
                    nhbVar.r.setAlpha(1.0f - (0.6f * i));
                    nhbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(nhb nhbVar, int i, Context context, w73 w73Var, as6 as6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, w73Var, as6Var, z, 1.39f, z2, z3);
        this.o0 = nhbVar;
    }
}

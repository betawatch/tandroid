// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y22 extends r0b {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y22(n6f n6fVar, Context context, fl4 fl4Var) {
        super(context, fl4Var, 0, null);
        this.O = (byte) 3;
        this.P = n6fVar;
    }

    @Override // r0b
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((yga) this.P).R0();
                break;
            default:
                super.a();
                break;
        }
    }

    @Override // r0b
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 3:
                super.e(z, z2);
                n6f n6fVar = (n6f) this.P;
                z4f z4fVar = n6fVar.n;
                if (!z2) {
                    ((TextView) z4fVar.d).animate().cancel();
                    ((TextView) n6fVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) z4fVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
                    break;
                }
            default:
                super.e(z, z2);
                break;
        }
    }

    @Override // android.view.View
    public final float getTranslationY() {
        switch (this.O) {
            case 0:
                return super.getTranslationY() - ((l32) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                i3a i3aVar = (i3a) ((st) this.P).e;
                super.onMeasure(i, qm8.g(i3aVar.e, i3aVar.n - i3aVar.r.getPaddingTop(), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.O) {
            case 0:
                super.setTranslationY(f + ((l32) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y22(int i, st stVar, e53 e53Var, Context context) {
        super(context, null, i, e53Var);
        this.O = (byte) 1;
        this.P = stVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y22(FrameLayout frameLayout, Context context, fl4 fl4Var, ave aveVar, byte b) {
        super(context, fl4Var, 1, aveVar);
        this.O = b;
        this.P = frameLayout;
    }
}

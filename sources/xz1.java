// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xz1 extends z12 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ ChatActivityEnterView D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz1(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar) {
        super(R.drawable.input_done, krdVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override // z12
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.d();
            default:
                return super.b();
        }
    }

    @Override // z12
    public final boolean c() {
        byte b = this.C0;
        ChatActivityEnterView chatActivityEnterView = this.D0;
        switch (b) {
            case 0:
                return !chatActivityEnterView.d() && chatActivityEnterView.K0 == Integer.MAX_VALUE;
            default:
                return !chatActivityEnterView.i4;
        }
    }

    @Override // z12, android.view.View
    public final void draw(Canvas canvas) {
        switch (this.C0) {
            case 0:
                if (!this.D0.G7) {
                    super.draw(canvas);
                    break;
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // z12
    public final boolean f() {
        switch (this.C0) {
            case 0:
                vj7 vj7Var = this.D0.P0;
                if ((vj7Var == null || vj7Var.x0) && this.w <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // z12
    public final boolean j() {
        switch (this.C0) {
            case 0:
                return this.D0.l6;
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.C0) {
            case 0:
                super.setAlpha(f);
                float f2 = ChatActivityEnterView.s9;
                this.D0.y2();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, krd krdVar) {
        super(i, krdVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}

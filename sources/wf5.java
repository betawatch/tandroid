// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wf5 implements me9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ og5 c;

    public wf5(og5 og5Var) {
        this.c = og5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // me9
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = af9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = af9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        og5 og5Var = this.c;
        og5Var.p1(tL_textWithEntities);
        ef5 ef5Var = og5Var.z1;
        if (ef5Var.o()) {
            ef5Var.k();
        } else {
            ef5Var.l();
        }
        c73 reactionsWindow = og5Var.C1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        og5Var.C1.getReactionsWindow().e();
        og5Var.C1.k();
    }

    @Override // me9
    public final boolean J() {
        return false;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        og5 og5Var = this.c;
        if (og5Var.F4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-og5Var.C1.getX(), -og5Var.C1.getY());
            float f4 = og5Var.G4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(og5Var.F4);
            canvas.restore();
        }
    }

    @Override // me9
    public final boolean n0() {
        return true;
    }

    @Override // me9
    public final void b0() {
    }
}

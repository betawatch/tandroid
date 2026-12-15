// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ye5 implements fd9 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ sf5 c;

    public ye5(sf5 sf5Var) {
        this.c = sf5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = ud9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = ud9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        sf5 sf5Var = this.c;
        sf5Var.o1(tL_textWithEntities);
        yd5 yd5Var = sf5Var.w1;
        if (yd5Var.o()) {
            yd5Var.k();
        } else {
            yd5Var.l();
        }
        z73 reactionsWindow = sf5Var.z1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        sf5Var.z1.getReactionsWindow().e();
        sf5Var.z1.k();
    }

    @Override // fd9
    public final boolean n() {
        return false;
    }

    @Override // fd9
    public final boolean o() {
        return false;
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        sf5 sf5Var = this.c;
        if (sf5Var.C4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-sf5Var.z1.getX(), -sf5Var.z1.getY());
            float f4 = sf5Var.D4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(sf5Var.C4);
            canvas.restore();
        }
    }

    @Override // fd9
    public final boolean x() {
        return true;
    }

    @Override // fd9
    public final void v() {
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zq4 extends FrameLayout implements y94, xsb {
    public ShapeDrawable a;
    public final atb b;
    public final y7b c;
    public final TextView d;
    public final qm0 e;

    public zq4(Context context, atb atbVar) {
        super(context);
        this.e = new qm0(0, this, q53.h, 380L, false);
        this.b = atbVar;
        y7b y7bVar = new y7b(atbVar, context, false);
        this.c = y7bVar;
        addView(y7bVar, vxe.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, vxe.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = etb.b0(gl.M(10.0f), yn2.o(etb.v0(etb.Nl, this.b), 25));
        }
        qm0 qm0Var = this.e;
        if (qm0Var.f != z || z2) {
            qm0Var.a(z, z2);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Nl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            qm0 qm0Var = this.e;
            if (qm0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                is3.b(canvas, this.a, gl.S1(0.9f, 1.0f, qm0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.d.setText(tL_messages_stickerSet.set.short_name);
        this.c.d(!tL_messages_stickerSet.documents.isEmpty() ? tL_messages_stickerSet.documents.get(0) : null, null, null, null, false, false);
    }

    @Override // xsb
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        atb atbVar = this.b;
        if (shapeDrawable != null) {
            etb.A1(yn2.o(etb.v0(etb.Nl, atbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(yn2.o(etb.v0(etb.Nl, atbVar), 229));
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}

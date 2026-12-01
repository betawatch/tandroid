// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x41 extends FrameLayout {
    public final era a;
    public final sua b;
    public final era c;
    public final atb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public x41(Context context, atb atbVar) {
        super(context);
        this.d = atbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(36.0f);
        int i = etb.Fi;
        ShapeDrawable K = etb.K(M, etb.w0(null, i, false));
        ytb M2 = cub.M(i);
        imageView.setBackground(K);
        cub.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, vxe.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTextSize(15);
        cub.W(eraVar, etb.G6, null);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        addView(eraVar, vxe.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        era eraVar2 = new era(context);
        this.c = eraVar2;
        eraVar2.setTextSize(14);
        int i2 = etb.z6;
        cub.W(eraVar2, i2, null);
        eraVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(eraVar2, vxe.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        sua suaVar = new sua(context);
        this.b = suaVar;
        suaVar.setTextSize(1, 13.0f);
        suaVar.setMaxLines(1);
        suaVar.setEllipsize(TextUtils.TruncateAt.END);
        cub.X(suaVar, i2, atbVar);
        suaVar.setGravity(ue6.a0 ? 5 : 3);
        suaVar.r = false;
        suaVar.setUseAlphaForEmoji(false);
        or7.i(suaVar);
        addView(suaVar, vxe.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = etb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = etb.j0;
            }
            canvas.drawRect(gl.M(ue6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - gl.M(ue6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ue6.a0;
        era eraVar = this.c;
        era eraVar2 = this.a;
        if (z2) {
            eraVar2.setPadding(eraVar.getTextWidth(), 0, 0, 0);
        } else {
            eraVar2.setPadding(0, 0, eraVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}

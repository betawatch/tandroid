// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class zm3 extends LinearLayout implements zr7 {
    public final int a;
    public final af0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public zm3(Context context) {
        super(context);
        this.a = xgc.t0;
        final byte b = 1;
        setOrientation(1);
        uub.h(wtb.a7, null, this);
        ym3 ym3Var = new ym3(context);
        ym3Var.a = new Path();
        Paint paint = new Paint(1);
        ym3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(wtb.w0(null, wtb.d6, false));
        paint.setShadowLayer(ol.M(1.33f), 0.0f, ol.M(0.33f), 503316480);
        ym3Var.setWillNotDraw(false);
        ym3Var.setOrientation(1);
        ym3Var.setPadding(ol.M(32.0f), ol.M(16.0f), ol.M(32.0f), ol.M(32.0f));
        af0 af0Var = new af0(context);
        this.b = af0Var;
        final xl3 xl3Var = (xl3) this;
        af0Var.setOnClickListener(new View.OnClickListener() { // from class: xm3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xl3 xl3Var2 = xl3Var;
                switch (b3) {
                    case 0:
                        xl3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        xl3Var2.f.L();
                        break;
                }
            }
        });
        a();
        ym3Var.addView(af0Var, sye.r(ds7.N1, ds7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        uub.X(textView, wtb.G6, null);
        textView.setTypeface(ol.o());
        ym3Var.addView(textView, sye.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.y6, null);
        ym3Var.addView(textView2, sye.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(ntb.f(wtb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, wtb.Ji, null);
        textView3.setTypeface(ol.o());
        textView3.setPadding(ol.M(14.0f), ol.M(14.0f), ol.M(14.0f), ol.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: xm3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xl3 xl3Var2 = xl3Var;
                switch (b3) {
                    case 0:
                        xl3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        xl3Var2.f.L();
                        break;
                }
            }
        });
        ym3Var.addView(textView3, sye.t(-1, -2, 49, 0, 18, 0, 0));
        addView(ym3Var, sye.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = gw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = gw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        af0 af0Var = this.b;
        if (document == null) {
            gw6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            af0Var.getImageReceiver().f();
            return;
        }
        bmb d = mr3.d(document.thumbs, wtb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(cr5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        af0Var.getImageReceiver().M(2);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.a).n(this, ds7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(of6.M0(2131747862, null));
            textView2.setText(of6.M0(2131747861, null));
            textView3.setVisibility(0);
            textView3.setText(of6.M0(2131751709, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(of6.M0(2131747858, null));
            textView2.setText(of6.M0(2131747857, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(of6.M0(2131747860, null));
            textView2.setText(of6.M0(2131747859, null));
            textView3.setVisibility(0);
            textView3.setText(of6.M0(2131751703, null));
        }
    }
}

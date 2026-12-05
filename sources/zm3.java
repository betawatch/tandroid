// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class zm3 extends LinearLayout implements nt7 {
    public final int a;
    public final bf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public zm3(Context context) {
        super(context);
        this.a = nic.t0;
        final byte b = 1;
        setOrientation(1);
        jwb.h(lvb.a7, null, this);
        ym3 ym3Var = new ym3(context);
        ym3Var.a = new Path();
        Paint paint = new Paint(1);
        ym3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(lvb.w0(null, lvb.d6, false));
        paint.setShadowLayer(pl.M(1.33f), 0.0f, pl.M(0.33f), 503316480);
        ym3Var.setWillNotDraw(false);
        ym3Var.setOrientation(1);
        ym3Var.setPadding(pl.M(32.0f), pl.M(16.0f), pl.M(32.0f), pl.M(32.0f));
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        final xl3 xl3Var = (xl3) this;
        bf0Var.setOnClickListener(new View.OnClickListener() { // from class: xm3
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
        ym3Var.addView(bf0Var, j0f.r(rt7.N1, rt7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        jwb.X(textView, lvb.G6, null);
        textView.setTypeface(pl.o());
        ym3Var.addView(textView, j0f.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, lvb.y6, null);
        ym3Var.addView(textView2, j0f.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(dvb.f(lvb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        jwb.X(textView3, lvb.Ji, null);
        textView3.setTypeface(pl.o());
        textView3.setPadding(pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), pl.M(14.0f));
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
        ym3Var.addView(textView3, j0f.t(-1, -2, 49, 0, 18, 0, 0));
        addView(ym3Var, j0f.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = sw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = sw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        bf0 bf0Var = this.b;
        if (document == null) {
            sw6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            bf0Var.getImageReceiver().f();
            return;
        }
        pnb d = nr3.d(document.thumbs, lvb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(lr5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        bf0Var.getImageReceiver().M(2);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.a).b(this, rt7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.a).n(this, rt7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(ag6.M0(2131747822, null));
            textView2.setText(ag6.M0(2131747821, null));
            textView3.setVisibility(0);
            textView3.setText(ag6.M0(2131751709, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(ag6.M0(2131747818, null));
            textView2.setText(ag6.M0(2131747817, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(ag6.M0(2131747820, null));
            textView2.setText(ag6.M0(2131747819, null));
            textView3.setVisibility(0);
            textView3.setText(ag6.M0(2131751703, null));
        }
    }
}

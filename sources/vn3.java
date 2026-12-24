// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class vn3 extends LinearLayout implements tw7 {
    public final int a;
    public final mf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public vn3(Context context) {
        super(context);
        this.a = znc.t0;
        final byte b = 1;
        setOrientation(1);
        r1c.h(p0c.U6, null, this);
        un3 un3Var = new un3(context);
        un3Var.a = new Path();
        Paint paint = new Paint(1);
        un3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(p0c.v0(null, p0c.X5, false));
        paint.setShadowLayer(bm.M(1.33f), 0.0f, bm.M(0.33f), 503316480);
        un3Var.setWillNotDraw(false);
        un3Var.setOrientation(1);
        un3Var.setPadding(bm.M(32.0f), bm.M(16.0f), bm.M(32.0f), bm.M(32.0f));
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        final tm3 tm3Var = (tm3) this;
        mf0Var.setOnClickListener(new View.OnClickListener() { // from class: tn3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tm3 tm3Var2 = tm3Var;
                switch (b3) {
                    case 0:
                        tm3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        tm3Var2.f.L();
                        break;
                }
            }
        });
        a();
        un3Var.addView(mf0Var, n6f.r(xw7.N1, xw7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        r1c.X(textView, p0c.A6, null);
        textView.setTypeface(bm.o());
        un3Var.addView(textView, n6f.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.s6, null);
        un3Var.addView(textView2, n6f.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(g0c.f(p0c.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        r1c.X(textView3, p0c.Bi, null);
        textView3.setTypeface(bm.o());
        textView3.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: tn3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tm3 tm3Var2 = tm3Var;
                switch (b3) {
                    case 0:
                        tm3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        tm3Var2.f.L();
                        break;
                }
            }
        });
        un3Var.addView(textView3, n6f.t(-1, -2, 49, 0, 18, 0, 0));
        addView(un3Var, n6f.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = uz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = uz6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        mf0 mf0Var = this.b;
        if (document == null) {
            uz6.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            mf0Var.getImageReceiver().f();
            return;
        }
        tsb d = os3.d(document.thumbs, p0c.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(gu5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        mf0Var.getImageReceiver().L(2);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(wi6.M0(2131747741, null));
            textView2.setText(wi6.M0(2131747740, null));
            textView3.setVisibility(0);
            textView3.setText(wi6.M0(2131751708, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(wi6.M0(2131747737, null));
            textView2.setText(wi6.M0(2131747736, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(wi6.M0(2131747739, null));
            textView2.setText(wi6.M0(2131747738, null));
            textView3.setVisibility(0);
            textView3.setText(wi6.M0(2131751702, null));
        }
    }
}

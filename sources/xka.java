// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xka extends LinearLayout implements zxb {
    public final cyb a;
    public final ad0 b;
    public final mf0 c;
    public final yva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public xka(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        setOrientation(0);
        this.b = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        yva yvaVar = new yva(context);
        this.d = yvaVar;
        yvaVar.setTextSize(15);
        yvaVar.setTypeface(bm.o());
        izb.W(yvaVar, gyb.A6, cybVar);
        this.h = new om(bm.M(24.0f), 7, yvaVar, false);
        this.n = new om(bm.M(24.0f), 7, yvaVar, false);
        yvaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        izb.X(textView, gyb.Bi, cybVar);
        int M = bm.M(10.0f);
        int i = gyb.xi;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        textView.setBackground(Y);
        izb.j(textView, Y, M2, null, cybVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
        if (!ki6.a0) {
            yvaVar.setGravity(19);
            addView(mf0Var, l3f.t(28, 28, 19, 18, 0, 18, 0));
            addView(yvaVar, l3f.q(0, -1, 1.0f, uv7.D1, 0, 0, 18, 0));
            addView(textView, l3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, l3f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        yvaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, l3f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, l3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(yvaVar, l3f.q(0, -1, 1.0f, uv7.D1, 18, 0, 0, 0));
        addView(mf0Var, l3f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void set(int i) {
        Long i2;
        TLRPC.User f = ilc.h(i).f();
        ad0 ad0Var = this.b;
        ad0Var.q(f);
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = i;
        mf0Var.g(f, ad0Var);
        String r = wlc.r(f);
        yva yvaVar = this.d;
        yvaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        om omVar = this.h;
        omVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        om omVar2 = this.n;
        omVar2.y = valueOf2;
        int i3 = gyb.ii;
        cyb cybVar = this.a;
        omVar.k(Integer.valueOf(gyb.u0(i3, cybVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                omVar.j(j, false);
                i2 = wlc.i(f);
                omVar2.k(Integer.valueOf(gyb.u0(i3, cybVar)));
                if (i2 == null) {
                    omVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    omVar2.g(null, false);
                } else {
                    omVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (omVar.d()) {
                    omVar = null;
                }
                yvaVar.setLeftDrawable(omVar);
                if (omVar2.d()) {
                    omVar2 = null;
                }
                yvaVar.i(omVar2);
                int i4 = cm7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(ki6.E(i4, ','));
            }
        }
        omVar.g(null, false);
        i2 = wlc.i(f);
        omVar2.k(Integer.valueOf(gyb.u0(i3, cybVar)));
        if (i2 == null) {
        }
        if (omVar.d()) {
        }
        yvaVar.setLeftDrawable(omVar);
        if (omVar2.d()) {
        }
        yvaVar.i(omVar2);
        int i42 = cm7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(ki6.E(i42, ','));
    }

    @Override // zxb
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        int u0 = gyb.u0(i, cybVar);
        yva yvaVar = this.d;
        yvaVar.setTextColor(u0);
        TextView textView = this.e;
        gyb.A1(gyb.u0(gyb.xi, cybVar), textView.getBackground());
        textView.invalidate();
        int u02 = gyb.u0(gyb.g6, cybVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = gyb.ii;
        this.n.k(Integer.valueOf(gyb.u0(i3, cybVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(gyb.u0(i3, cybVar)));
                yvaVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}

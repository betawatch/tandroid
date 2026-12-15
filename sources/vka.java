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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vka extends LinearLayout implements xxb {
    public final ayb a;
    public final ad0 b;
    public final mf0 c;
    public final wva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public vka(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        setOrientation(0);
        this.b = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        wva wvaVar = new wva(context);
        this.d = wvaVar;
        wvaVar.setTextSize(15);
        wvaVar.setTypeface(bm.o());
        gzb.W(wvaVar, eyb.A6, aybVar);
        this.h = new om(bm.M(24.0f), 7, wvaVar, false);
        this.n = new om(bm.M(24.0f), 7, wvaVar, false);
        wvaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        gzb.X(textView, eyb.Bi, aybVar);
        int M = bm.M(10.0f);
        int i = eyb.xi;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        textView.setBackground(Y);
        gzb.j(textView, Y, M2, null, aybVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.g6, aybVar, PorterDuff.Mode.SRC_IN);
        if (!ii6.a0) {
            wvaVar.setGravity(19);
            addView(mf0Var, j3f.t(28, 28, 19, 18, 0, 18, 0));
            addView(wvaVar, j3f.q(0, -1, 1.0f, sv7.D1, 0, 0, 18, 0));
            addView(textView, j3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, j3f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        wvaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, j3f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, j3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(wvaVar, j3f.q(0, -1, 1.0f, sv7.D1, 18, 0, 0, 0));
        addView(mf0Var, j3f.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ii));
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
        TLRPC.User f = glc.h(i).f();
        ad0 ad0Var = this.b;
        ad0Var.q(f);
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = i;
        mf0Var.g(f, ad0Var);
        String r = tlc.r(f);
        wva wvaVar = this.d;
        wvaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        om omVar = this.h;
        omVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        om omVar2 = this.n;
        omVar2.y = valueOf2;
        int i3 = eyb.ii;
        ayb aybVar = this.a;
        omVar.k(Integer.valueOf(eyb.u0(i3, aybVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                omVar.j(j, false);
                i2 = tlc.i(f);
                omVar2.k(Integer.valueOf(eyb.u0(i3, aybVar)));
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
                wvaVar.setLeftDrawable(omVar);
                if (omVar2.d()) {
                    omVar2 = null;
                }
                wvaVar.i(omVar2);
                int i4 = am7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(ii6.E(i4, ','));
            }
        }
        omVar.g(null, false);
        i2 = tlc.i(f);
        omVar2.k(Integer.valueOf(eyb.u0(i3, aybVar)));
        if (i2 == null) {
        }
        if (omVar.d()) {
        }
        wvaVar.setLeftDrawable(omVar);
        if (omVar2.d()) {
        }
        wvaVar.i(omVar2);
        int i42 = am7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(ii6.E(i42, ','));
    }

    @Override // xxb
    public final void updateColors() {
        int i = eyb.A6;
        ayb aybVar = this.a;
        int u0 = eyb.u0(i, aybVar);
        wva wvaVar = this.d;
        wvaVar.setTextColor(u0);
        TextView textView = this.e;
        eyb.A1(eyb.u0(eyb.xi, aybVar), textView.getBackground());
        textView.invalidate();
        int u02 = eyb.u0(eyb.g6, aybVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = eyb.ii;
        this.n.k(Integer.valueOf(eyb.u0(i3, aybVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(eyb.u0(i3, aybVar)));
                wvaVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}

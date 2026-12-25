// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zi7 extends FrameLayout implements r28, w6c {
    public static final wi7 n;
    public static final wi7 r;
    public final int a;
    public final yg0 b;
    public final q4b c;
    public final TextView d;
    public final le0 e;
    public final skb f;
    public TLObject h;

    static {
        int i = d7c.s6;
        n = new wi7(R.drawable.msg_mini_checks, i);
        r = new wi7(R.drawable.mini_checklist_done_outline, i);
    }

    public zi7(Context context) {
        super(context);
        this.a = yuc.w0;
        this.e = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(18.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setEllipsizeByGradient(!uo6.a0);
        q4bVar.setImportantForAccessibility(2);
        f8c.W(q4bVar, d7c.y8, null);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        this.f = new skb(this);
        q4bVar.setDrawablePadding(cn.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        f8c.X(textView, d7c.s6, null);
        textView.setGravity(uo6.a0 ? 5 : 3);
        if (uo6.a0) {
            addView(yg0Var, eff.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(q4bVar, eff.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, eff.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(yg0Var, eff.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(q4bVar, eff.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, eff.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        pn a = this.f.a(tLObject, d7c.v0(null, d7c.t9, false), false);
        q4b q4bVar = this.c;
        q4bVar.i(a);
        if (tLObject != null) {
            le0 le0Var = this.e;
            le0Var.o(tLObject);
            this.b.m(tz5.m(this.a, 1, tLObject), "50_50", le0Var, tLObject);
            q4bVar.l(h03.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            q4bVar.setTranslationY(cn.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), uo6.O(i)));
            textView.setVisibility(0);
            q4bVar.setTranslationY(0.0f);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t9));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.v5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, d7c.v0(null, d7c.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        v28.f(this.a).b(this, v28.v5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        v28.f(this.a).n(this, v28.v5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = uo6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = y50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        skb skbVar = this.f;
        if (skbVar != null) {
            try {
                pn pnVar = skbVar.a;
                if (pnVar != null) {
                    int v0 = d7c.v0(null, d7c.t9, false);
                    Integer num = pnVar.J;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    pnVar.k(Integer.valueOf(v0));
                    q4b q4bVar = this.c;
                    if (q4bVar != null) {
                        q4bVar.invalidate();
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z9c extends ai9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ cac r;

    public z9c(cac cacVar) {
        this.r = cacVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.b() >= this.f && cj9Var.b() < this.h;
    }

    public final void E() {
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.n = -1;
        this.c = 2;
        this.d = true;
        ArrayList arrayList = this.r.f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i = this.c;
        int i2 = i + 1;
        this.e = i;
        int i3 = i + 2;
        this.c = i3;
        this.f = i2;
        int size = (arrayList.size() - 1) + i3;
        this.h = size;
        this.c = size + 1;
        this.n = size;
    }

    @Override // gi9
    public final int b() {
        return this.c;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == this.d) {
            return 2;
        }
        if (i == this.e) {
            return 3;
        }
        return i == this.n ? 5 : 4;
    }

    @Override // gi9
    public final void f() {
        E();
        super.f();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        int i2 = this.e;
        cac cacVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(cacVar.F);
        }
        if (d(i) == 4) {
            xj5 xj5Var = (xj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) cacVar.f.get(i - this.f);
            xj5Var.e(chat, chat.title, (String) cacVar.h.get(i - this.f), i != this.h - 1);
            xj5Var.c(cacVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            dac dacVar = new dac(context);
            ImageView imageView = new ImageView(context);
            int i2 = p0c.g9;
            r1c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            xu2.s(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            dacVar.addView(textView, n6f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            dacVar.a = textView2;
            r1c.X(textView2, p0c.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            dacVar.addView(textView2, n6f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            m91 m91Var = new m91(context, new Paint(1), textPaint);
            m91Var.setWillNotDraw(false);
            m91Var.addView(imageView, n6f.e(-2, -2, 1));
            dacVar.addView(m91Var, n6f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(wi6.M0(2131743516, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            cac cacVar = this.r;
            cacVar.y = dacVar;
            int i3 = cacVar.H;
            cacVar.y.setMessageText(i3 == 0 ? wi6.M0(2131743513, null) : i3 == 1 ? wi6.M0(2131743514, null) : wi6.M0(2131743515, null));
            oi9 oi9Var = new oi9(-1, -2);
            ((ViewGroup.MarginLayoutParams) oi9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) oi9Var).topMargin = bm.M(23.0f);
            cacVar.y.setLayoutParams(oi9Var);
            view = dacVar;
        } else if (i == 2) {
            aoa aoaVar = new aoa(viewGroup.getContext(), (nu9) null);
            Drawable X0 = p0c.X0(viewGroup.getContext(), R.drawable.greydivider, p0c.V6);
            int i4 = p0c.U6;
            ColorDrawable colorDrawable = new ColorDrawable(p0c.v0(null, i4, false));
            jp2 jp2Var = new jp2(colorDrawable, X0);
            jp2Var.x = true;
            aoaVar.setBackground(jp2Var);
            r1c.x(aoaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = aoaVar;
        } else if (i != 3) {
            view = i != 5 ? new xj5(viewGroup.getContext(), 1, 0, false) : new s54(viewGroup.getContext(), bm.M(12.0f));
        } else {
            jm5 jm5Var = new jm5(viewGroup.getContext(), p0c.F6, 21, 8, false, null);
            jm5Var.setHeight(54);
            jm5Var.setText(wi6.M0(2131748882, null));
            view = jm5Var;
        }
        return new lh9(view);
    }
}

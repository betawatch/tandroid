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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yzb extends t99 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ b0c r;

    public yzb(b0c b0cVar) {
        this.r = b0cVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.b() >= this.f && xa9Var.b() < this.h;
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

    @Override // aa9
    public final int b() {
        return this.c;
    }

    @Override // aa9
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

    @Override // aa9
    public final void f() {
        E();
        super.f();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        int i2 = this.e;
        b0c b0cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(b0cVar.F);
        }
        if (d(i) == 4) {
            ue5 ue5Var = (ue5) view;
            TLRPC.Chat chat = (TLRPC.Chat) b0cVar.f.get(i - this.f);
            ue5Var.e(chat, chat.title, (String) b0cVar.h.get(i - this.f), i != this.h - 1);
            ue5Var.c(b0cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            c0c c0cVar = new c0c(context);
            ImageView imageView = new ImageView(context);
            int i2 = brb.m9;
            asb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            te4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            c0cVar.addView(textView, dve.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            c0cVar.a = textView2;
            asb.X(textView2, brb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            c0cVar.addView(textView2, dve.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(hm.L(12.0f));
            textPaint.setTypeface(hm.o());
            d91 d91Var = new d91(context, new Paint(1), textPaint);
            d91Var.setWillNotDraw(false);
            d91Var.addView(imageView, dve.e(-2, -2, 1));
            c0cVar.addView(d91Var, dve.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(nd6.M0(2131743662, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            b0c b0cVar = this.r;
            b0cVar.y = c0cVar;
            int i3 = b0cVar.H;
            b0cVar.y.setMessageText(i3 == 0 ? nd6.M0(2131743659, null) : i3 == 1 ? nd6.M0(2131743660, null) : nd6.M0(2131743661, null));
            ja9 ja9Var = new ja9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin = hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) ja9Var).topMargin = hm.L(23.0f);
            b0cVar.y.setLayoutParams(ja9Var);
            view = c0cVar;
        } else if (i == 2) {
            kfa kfaVar = new kfa(viewGroup.getContext(), (mk9) null);
            Drawable W0 = brb.W0(viewGroup.getContext(), R.drawable.greydivider, brb.b7);
            int i4 = brb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(brb.w0(null, i4, false));
            go2 go2Var = new go2(colorDrawable, W0);
            go2Var.x = true;
            kfaVar.setBackground(go2Var);
            asb.x(kfaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = kfaVar;
        } else if (i != 3) {
            view = i != 5 ? new ue5(viewGroup.getContext(), 1, 0, false) : new y34(viewGroup.getContext(), hm.L(12.0f));
        } else {
            fh5 fh5Var = new fh5(viewGroup.getContext(), brb.L6, 21, 8, false, null);
            fh5Var.setHeight(54);
            fh5Var.setText(nd6.M0(2131748932, null));
            view = fh5Var;
        }
        return new e99(view);
    }
}

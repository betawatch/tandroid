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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xhc extends to9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ aic r;

    public xhc(aic aicVar) {
        this.r = aicVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.b() >= this.f && vp9Var.b() < this.h;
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

    @Override // zo9
    public final int b() {
        return this.c;
    }

    @Override // zo9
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

    @Override // zo9
    public final void f() {
        E();
        super.f();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        int i2 = this.e;
        aic aicVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(aicVar.I);
        }
        if (d(i) == 4) {
            mp5 mp5Var = (mp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) aicVar.f.get(i - this.f);
            mp5Var.e(chat, chat.title, (String) aicVar.h.get(i - this.f), i != this.h - 1);
            mp5Var.c(aicVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            bic bicVar = new bic(context);
            ImageView imageView = new ImageView(context);
            int i2 = l8c.g9;
            n9c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            rl4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            bicVar.addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            bicVar.a = textView2;
            n9c.X(textView2, l8c.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            bicVar.addView(textView2, mgf.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(cn.M(12.0f));
            textPaint.setTypeface(cn.o());
            fb1 fb1Var = new fb1(context, new Paint(1), textPaint);
            fb1Var.setWillNotDraw(false);
            fb1Var.addView(imageView, mgf.e(-2, -2, 1));
            bicVar.addView(fb1Var, mgf.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(xo6.M0(2131743485, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            aic aicVar = this.r;
            aicVar.y = bicVar;
            int i3 = aicVar.K;
            aicVar.y.setMessageText(i3 == 0 ? xo6.M0(2131743482, null) : i3 == 1 ? xo6.M0(2131743483, null) : xo6.M0(2131743484, null));
            hp9 hp9Var = new hp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin = cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(23.0f);
            aicVar.y.setLayoutParams(hp9Var);
            view = bicVar;
        } else if (i == 2) {
            qva qvaVar = new qva(viewGroup.getContext(), (dg9) null);
            Drawable Y0 = l8c.Y0(viewGroup.getContext(), R.drawable.greydivider, l8c.V6);
            int i4 = l8c.U6;
            ColorDrawable colorDrawable = new ColorDrawable(l8c.v0(null, i4, false));
            sr2 sr2Var = new sr2(colorDrawable, Y0);
            sr2Var.x = true;
            qvaVar.setBackground(sr2Var);
            n9c.x(qvaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = qvaVar;
        } else if (i != 3) {
            view = i != 5 ? new mp5(viewGroup.getContext(), 1, 0, false) : new u94(viewGroup.getContext(), cn.M(12.0f));
        } else {
            xr5 xr5Var = new xr5(viewGroup.getContext(), l8c.F6, 21, 8, false, null);
            xr5Var.setHeight(54);
            xr5Var.setText(xo6.M0(2131748849, null));
            view = xr5Var;
        }
        return new eo9(view);
    }
}

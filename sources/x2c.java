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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x2c extends lc9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ a3c r;

    public x2c(a3c a3cVar) {
        this.r = a3cVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.b() >= this.f && pd9Var.b() < this.h;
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

    @Override // sc9
    public final int b() {
        return this.c;
    }

    @Override // sc9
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

    @Override // sc9
    public final void f() {
        E();
        super.f();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        int i2 = this.e;
        a3c a3cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(a3cVar.F);
        }
        if (d(i) == 4) {
            vg5 vg5Var = (vg5) view;
            TLRPC.Chat chat = (TLRPC.Chat) a3cVar.f.get(i - this.f);
            vg5Var.e(chat, chat.title, (String) a3cVar.h.get(i - this.f), i != this.h - 1);
            vg5Var.c(a3cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            b3c b3cVar = new b3c(context);
            ImageView imageView = new ImageView(context);
            int i2 = xtb.m9;
            vub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            jg4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            b3cVar.addView(textView, tye.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            b3cVar.a = textView2;
            vub.X(textView2, xtb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            b3cVar.addView(textView2, tye.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(ol.M(12.0f));
            textPaint.setTypeface(ol.o());
            a91 a91Var = new a91(context, new Paint(1), textPaint);
            a91Var.setWillNotDraw(false);
            a91Var.addView(imageView, tye.e(-2, -2, 1));
            b3cVar.addView(a91Var, tye.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(pf6.M0(2131743680, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            a3c a3cVar = this.r;
            a3cVar.y = b3cVar;
            int i3 = a3cVar.H;
            a3cVar.y.setMessageText(i3 == 0 ? pf6.M0(2131743677, null) : i3 == 1 ? pf6.M0(2131743678, null) : pf6.M0(2131743679, null));
            bd9 bd9Var = new bd9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin = ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = ol.M(23.0f);
            a3cVar.y.setLayoutParams(bd9Var);
            view = b3cVar;
        } else if (i == 2) {
            fia fiaVar = new fia(viewGroup.getContext(), (dn9) null);
            Drawable W0 = xtb.W0(viewGroup.getContext(), R.drawable.greydivider, xtb.b7);
            int i4 = xtb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(xtb.w0(null, i4, false));
            po2 po2Var = new po2(colorDrawable, W0);
            po2Var.x = true;
            fiaVar.setBackground(po2Var);
            vub.x(fiaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = fiaVar;
        } else if (i != 3) {
            view = i != 5 ? new vg5(viewGroup.getContext(), 1, 0, false) : new w44(viewGroup.getContext(), ol.M(12.0f));
        } else {
            gj5 gj5Var = new gj5(viewGroup.getContext(), xtb.L6, 21, 8, false, null);
            gj5Var.setHeight(54);
            gj5Var.setText(pf6.M0(2131748956, null));
            view = gj5Var;
        }
        return new wb9(view);
    }
}

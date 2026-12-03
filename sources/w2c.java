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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w2c extends kc9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ z2c r;

    public w2c(z2c z2cVar) {
        this.r = z2cVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.b() >= this.f && od9Var.b() < this.h;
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

    @Override // rc9
    public final int b() {
        return this.c;
    }

    @Override // rc9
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

    @Override // rc9
    public final void f() {
        E();
        super.f();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        int i2 = this.e;
        z2c z2cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(z2cVar.F);
        }
        if (d(i) == 4) {
            ug5 ug5Var = (ug5) view;
            TLRPC.Chat chat = (TLRPC.Chat) z2cVar.f.get(i - this.f);
            ug5Var.e(chat, chat.title, (String) z2cVar.h.get(i - this.f), i != this.h - 1);
            ug5Var.c(z2cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            a3c a3cVar = new a3c(context);
            ImageView imageView = new ImageView(context);
            int i2 = wtb.m9;
            uub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            ig4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            a3cVar.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            a3cVar.a = textView2;
            uub.X(textView2, wtb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            a3cVar.addView(textView2, sye.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(ol.M(12.0f));
            textPaint.setTypeface(ol.o());
            a91 a91Var = new a91(context, new Paint(1), textPaint);
            a91Var.setWillNotDraw(false);
            a91Var.addView(imageView, sye.e(-2, -2, 1));
            a3cVar.addView(a91Var, sye.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(of6.M0(2131743680, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            z2c z2cVar = this.r;
            z2cVar.y = a3cVar;
            int i3 = z2cVar.H;
            z2cVar.y.setMessageText(i3 == 0 ? of6.M0(2131743677, null) : i3 == 1 ? of6.M0(2131743678, null) : of6.M0(2131743679, null));
            ad9 ad9Var = new ad9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ad9Var).bottomMargin = ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ad9Var).topMargin = ol.M(23.0f);
            z2cVar.y.setLayoutParams(ad9Var);
            view = a3cVar;
        } else if (i == 2) {
            eia eiaVar = new eia(viewGroup.getContext(), (cn9) null);
            Drawable W0 = wtb.W0(viewGroup.getContext(), R.drawable.greydivider, wtb.b7);
            int i4 = wtb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i4, false));
            po2 po2Var = new po2(colorDrawable, W0);
            po2Var.x = true;
            eiaVar.setBackground(po2Var);
            uub.x(eiaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = eiaVar;
        } else if (i != 3) {
            view = i != 5 ? new ug5(viewGroup.getContext(), 1, 0, false) : new w44(viewGroup.getContext(), ol.M(12.0f));
        } else {
            fj5 fj5Var = new fj5(viewGroup.getContext(), wtb.L6, 21, 8, false, null);
            fj5Var.setHeight(54);
            fj5Var.setText(of6.M0(2131748956, null));
            view = fj5Var;
        }
        return new vb9(view);
    }
}

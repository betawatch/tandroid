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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            wg5 wg5Var = (wg5) view;
            TLRPC.Chat chat = (TLRPC.Chat) a3cVar.f.get(i - this.f);
            wg5Var.e(chat, chat.title, (String) a3cVar.h.get(i - this.f), i != this.h - 1);
            wg5Var.c(a3cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            b3c b3cVar = new b3c(context);
            ImageView imageView = new ImageView(context);
            int i2 = wtb.m9;
            uub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zt2.t(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            b3cVar.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            b3cVar.a = textView2;
            uub.X(textView2, wtb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            b3cVar.addView(textView2, sye.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(pl.M(12.0f));
            textPaint.setTypeface(pl.o());
            b91 b91Var = new b91(context, new Paint(1), textPaint);
            b91Var.setWillNotDraw(false);
            b91Var.addView(imageView, sye.e(-2, -2, 1));
            b3cVar.addView(b91Var, sye.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(qf6.M0(2131743678, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            a3c a3cVar = this.r;
            a3cVar.y = b3cVar;
            int i3 = a3cVar.H;
            a3cVar.y.setMessageText(i3 == 0 ? qf6.M0(2131743675, null) : i3 == 1 ? qf6.M0(2131743676, null) : qf6.M0(2131743677, null));
            bd9 bd9Var = new bd9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin = pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = pl.M(23.0f);
            a3cVar.y.setLayoutParams(bd9Var);
            view = b3cVar;
        } else if (i == 2) {
            fia fiaVar = new fia(viewGroup.getContext(), (ep9) null);
            Drawable W0 = wtb.W0(viewGroup.getContext(), R.drawable.greydivider, wtb.b7);
            int i4 = wtb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i4, false));
            qo2 qo2Var = new qo2(colorDrawable, W0);
            qo2Var.x = true;
            fiaVar.setBackground(qo2Var);
            uub.x(fiaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = fiaVar;
        } else if (i != 3) {
            view = i != 5 ? new wg5(viewGroup.getContext(), 1, 0, false) : new x44(viewGroup.getContext(), pl.M(12.0f));
        } else {
            hj5 hj5Var = new hj5(viewGroup.getContext(), wtb.L6, 21, 8, false, null);
            hj5Var.setHeight(54);
            hj5Var.setText(qf6.M0(2131748956, null));
            view = hj5Var;
        }
        return new wb9(view);
    }
}

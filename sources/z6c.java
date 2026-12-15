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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z6c extends zf9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ c7c r;

    public z6c(c7c c7cVar) {
        this.r = c7cVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.b() >= this.f && bh9Var.b() < this.h;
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

    @Override // fg9
    public final int b() {
        return this.c;
    }

    @Override // fg9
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

    @Override // fg9
    public final void f() {
        E();
        super.f();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        int i2 = this.e;
        c7c c7cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(c7cVar.F);
        }
        if (d(i) == 4) {
            hj5 hj5Var = (hj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) c7cVar.f.get(i - this.f);
            hj5Var.e(chat, chat.title, (String) c7cVar.h.get(i - this.f), i != this.h - 1);
            hj5Var.c(c7cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            d7c d7cVar = new d7c(context);
            ImageView imageView = new ImageView(context);
            int i2 = vxb.g9;
            xyb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zu2.s(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            d7cVar.addView(textView, x2f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            d7cVar.a = textView2;
            xyb.X(textView2, vxb.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            d7cVar.addView(textView2, x2f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            p91 p91Var = new p91(context, new Paint(1), textPaint);
            p91Var.setWillNotDraw(false);
            p91Var.addView(imageView, x2f.e(-2, -2, 1));
            d7cVar.addView(p91Var, x2f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(fi6.M0(2131743597, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            c7c c7cVar = this.r;
            c7cVar.y = d7cVar;
            int i3 = c7cVar.H;
            c7cVar.y.setMessageText(i3 == 0 ? fi6.M0(2131743594, null) : i3 == 1 ? fi6.M0(2131743595, null) : fi6.M0(2131743596, null));
            ng9 ng9Var = new ng9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ng9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ng9Var).topMargin = bm.M(23.0f);
            c7cVar.y.setLayoutParams(ng9Var);
            view = d7cVar;
        } else if (i == 2) {
            wla wlaVar = new wla(viewGroup.getContext(), (ms9) null);
            Drawable W0 = vxb.W0(viewGroup.getContext(), R.drawable.greydivider, vxb.V6);
            int i4 = vxb.U6;
            ColorDrawable colorDrawable = new ColorDrawable(vxb.v0(null, i4, false));
            lp2 lp2Var = new lp2(colorDrawable, W0);
            lp2Var.x = true;
            wlaVar.setBackground(lp2Var);
            xyb.x(wlaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = wlaVar;
        } else if (i != 3) {
            view = i != 5 ? new hj5(viewGroup.getContext(), 1, 0, false) : new r54(viewGroup.getContext(), bm.M(12.0f));
        } else {
            tl5 tl5Var = new tl5(viewGroup.getContext(), vxb.F6, 21, 8, false, null);
            tl5Var.setHeight(54);
            tl5Var.setText(fi6.M0(2131748931, null));
            view = tl5Var;
        }
        return new kf9(view);
    }
}

// default package

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zz6 extends vp {
    public x07 E;
    public final long F;
    public long G;
    public final d1 H;
    public final z07 f;
    public final zy6 h;
    public final Context n;
    public r07 r;
    public ArrayList s;
    public yz6 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zz6(Context context) {
        super(r3, r0 == 0 ? d2f.e(r3) : r0);
        ContextThemeWrapper a = d2f.a(context, false);
        int g = d2f.g(a, R.attr.mediaRouteTheme);
        this.r = r07.c;
        this.H = new d1(this, (byte) 8);
        Context context2 = getContext();
        this.f = z07.d(context2);
        this.h = new zy6(this, (byte) 2);
        this.n = context2;
        this.F = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            z07.b();
            ArrayList arrayList = new ArrayList(z07.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                x07 x07Var = (x07) arrayList.get(i);
                if (x07Var.d() || !x07Var.g || !x07Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, bz6.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.G;
            long j = this.F;
            if (uptimeMillis < j) {
                d1 d1Var = this.H;
                d1Var.removeMessages(1);
                d1Var.sendMessageAtTime(d1Var.obtainMessage(1, arrayList), this.G + j);
            } else {
                this.G = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
            }
        }
    }

    public final void f(r07 r07Var) {
        if (r07Var == null) {
            eg6.i("selector must not be null");
            return;
        }
        if (this.r.equals(r07Var)) {
            return;
        }
        this.r = r07Var;
        if (this.y) {
            z07 z07Var = this.f;
            zy6 zy6Var = this.h;
            z07Var.h(zy6Var);
            z07Var.a(r07Var, zy6Var, 1);
        }
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        this.f.a(this.r, this.h, 1);
        e();
    }

    @Override // vp, ms2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(d2f.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new yz6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new l96());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : c2f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.H.removeMessages(1);
    }
}

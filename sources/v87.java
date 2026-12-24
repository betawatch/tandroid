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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v87 extends er {
    public t97 H;
    public final long I;
    public long J;
    public final c1 K;
    public final v97 f;
    public final w77 h;
    public final Context n;
    public n97 r;
    public ArrayList s;
    public u87 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v87(Context context) {
        super(r3, r0 == 0 ? aif.e(r3) : r0);
        ContextThemeWrapper a = aif.a(context, false);
        int g = aif.g(a, R.attr.mediaRouteTheme);
        this.r = n97.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = v97.d(context2);
        this.h = new w77(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            v97.b();
            ArrayList arrayList = new ArrayList(v97.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                t97 t97Var = (t97) arrayList.get(i);
                if (t97Var.d() || !t97Var.g || !t97Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, y77.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.J;
            long j = this.I;
            if (uptimeMillis < j) {
                c1 c1Var = this.K;
                c1Var.removeMessages(1);
                c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.J + j);
            } else {
                this.J = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
            }
        }
    }

    public final void f(n97 n97Var) {
        if (n97Var == null) {
            wo6.j("selector must not be null");
            return;
        }
        if (this.r.equals(n97Var)) {
            return;
        }
        this.r = n97Var;
        if (this.y) {
            v97 v97Var = this.f;
            w77 w77Var = this.h;
            v97Var.h(w77Var);
            v97Var.a(n97Var, w77Var, 1);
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

    @Override // er, kv2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(aif.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new u87(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new di6());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : zhf.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}

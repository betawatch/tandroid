// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z77 extends er {
    public TextView H;
    public LinearLayout I;
    public Button J;
    public ProgressBar K;
    public ListView L;
    public x77 M;
    public final vl N;
    public boolean O;
    public long P;
    public final c1 Q;
    public final v97 f;
    public final w77 h;
    public n97 n;
    public ArrayList r;
    public TextView s;
    public TextView w;
    public RelativeLayout x;
    public TextView y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z77(Context context) {
        super(r3, r1 == 0 ? aif.e(r3) : r1);
        byte b = 0;
        ContextThemeWrapper a = aif.a(context, false);
        int g = aif.g(a, R.attr.mediaRouteTheme);
        this.n = n97.c;
        this.Q = new c1(this, (byte) 7);
        this.f = v97.d(getContext());
        this.h = new w77(this, b);
        this.N = new vl(this, (byte) 8);
    }

    @Override // er, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            getContext().unregisterReceiver(this.N);
        } catch (IllegalArgumentException unused) {
        }
        super.dismiss();
    }

    public final void e(List list) {
        this.P = SystemClock.uptimeMillis();
        this.r.clear();
        this.r.addAll(list);
        this.M.notifyDataSetChanged();
        c1 c1Var = this.Q;
        c1Var.removeMessages(3);
        c1Var.removeMessages(2);
        if (!list.isEmpty()) {
            i(1);
        } else {
            i(0);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(2), 5000L);
        }
    }

    public final void f() {
        if (this.O) {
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
                if (t97Var.d() || !t97Var.g || !t97Var.h(this.n)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, y77.b);
            if (SystemClock.uptimeMillis() - this.P >= 300) {
                e(arrayList);
                return;
            }
            c1 c1Var = this.Q;
            c1Var.removeMessages(1);
            c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.P + 300);
        }
    }

    public final void h(n97 n97Var) {
        if (n97Var == null) {
            wo6.j("selector must not be null");
            return;
        }
        if (this.n.equals(n97Var)) {
            return;
        }
        this.n = n97Var;
        if (this.O) {
            v97 v97Var = this.f;
            w77 w77Var = this.h;
            v97Var.h(w77Var);
            v97Var.a(n97Var, w77Var, 1);
        }
        f();
    }

    public final void i(int i) {
        if (i == 0) {
            setTitle(R.string.mr_chooser_title);
            this.L.setVisibility(8);
            this.w.setVisibility(0);
            this.K.setVisibility(0);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(8);
            this.x.setVisibility(8);
            return;
        }
        if (i == 1) {
            setTitle(R.string.mr_chooser_title);
            this.L.setVisibility(0);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(8);
            this.x.setVisibility(8);
            return;
        }
        if (i == 2) {
            setTitle(R.string.mr_chooser_title);
            this.L.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(0);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(4);
            this.x.setVisibility(0);
            return;
        }
        if (i != 3) {
            return;
        }
        setTitle(R.string.mr_chooser_zero_routes_found_title);
        this.L.setVisibility(8);
        this.w.setVisibility(8);
        this.K.setVisibility(8);
        this.I.setVisibility(0);
        this.J.setVisibility(0);
        this.H.setVisibility(0);
        this.x.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.f.a(this.n, this.h, 1);
        f();
        c1 c1Var = this.Q;
        c1Var.removeMessages(2);
        c1Var.removeMessages(3);
        c1Var.removeMessages(1);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(2), 5000L);
    }

    @Override // er, kv2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z;
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.r = new ArrayList();
        this.M = new x77(getContext(), this.r);
        this.s = (TextView) findViewById(R.id.mr_chooser_title);
        this.w = (TextView) findViewById(R.id.mr_chooser_searching);
        this.x = (RelativeLayout) findViewById(R.id.mr_chooser_wifi_warning_container);
        this.y = (TextView) findViewById(R.id.mr_chooser_wifi_warning_description);
        this.H = (TextView) findViewById(R.id.mr_chooser_wifi_learn_more);
        this.I = (LinearLayout) findViewById(R.id.mr_chooser_ok_button_container);
        this.J = (Button) findViewById(R.id.mr_chooser_ok_button);
        this.K = (ProgressBar) findViewById(R.id.mr_chooser_search_progress_bar);
        Context context = getContext();
        Boolean bool = e7f.a;
        boolean z2 = false;
        byte b = 1;
        if (bool == null) {
            if (!e7f.c(context)) {
                PackageManager packageManager = context.getPackageManager();
                Boolean bool2 = e7f.e;
                if (bool2 == null) {
                    bool2 = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                    e7f.e = bool2;
                }
                if (!bool2.booleanValue() && !e7f.a(context) && !e7f.d(context)) {
                    z = true;
                    bool = Boolean.valueOf(z);
                    e7f.a = bool;
                }
            }
            z = false;
            bool = Boolean.valueOf(z);
            e7f.a = bool;
        }
        if (!bool.booleanValue()) {
            Boolean bool3 = e7f.c;
            if (bool3 == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (Build.VERSION.SDK_INT >= 30 && sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z2 = true;
                }
                bool3 = Boolean.valueOf(z2);
                e7f.c = bool3;
            }
            if (!bool3.booleanValue()) {
                if (e7f.c(context) || e7f.b(context.getResources())) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
                } else if (e7f.d(context)) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_tv);
                } else {
                    PackageManager packageManager2 = context.getPackageManager();
                    Boolean bool4 = e7f.e;
                    if (bool4 == null) {
                        bool4 = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.watch"));
                        e7f.e = bool4;
                    }
                    string = bool4.booleanValue() ? context.getString(R.string.mr_chooser_wifi_warning_description_watch) : e7f.a(context) ? context.getString(R.string.mr_chooser_wifi_warning_description_car) : context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
                }
                this.y.setText(string);
                this.H.setMovementMethod(LinkMovementMethod.getInstance());
                this.J.setOnClickListener(new jx6(this, b));
                ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
                this.L = listView;
                listView.setAdapter((ListAdapter) this.M);
                this.L.setOnItemClickListener(this.M);
                this.L.setEmptyView(findViewById(android.R.id.empty));
                getWindow().setLayout(zhf.a(getContext()), -2);
                getContext().registerReceiver(this.N, new IntentFilter("android.intent.action.SCREEN_OFF"));
            }
        }
        string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
        this.y.setText(string);
        this.H.setMovementMethod(LinkMovementMethod.getInstance());
        this.J.setOnClickListener(new jx6(this, b));
        ListView listView2 = (ListView) findViewById(R.id.mr_chooser_list);
        this.L = listView2;
        listView2.setAdapter((ListAdapter) this.M);
        this.L.setOnItemClickListener(this.M);
        this.L.setEmptyView(findViewById(android.R.id.empty));
        getWindow().setLayout(zhf.a(getContext()), -2);
        getContext().registerReceiver(this.N, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.O = false;
        this.f.h(this.h);
        c1 c1Var = this.Q;
        c1Var.removeMessages(1);
        c1Var.removeMessages(2);
        c1Var.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // er, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.s.setText(charSequence);
    }

    @Override // er, android.app.Dialog
    public final void setTitle(int i) {
        this.s.setText(i);
    }
}

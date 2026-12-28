// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z17 extends of9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public x17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ b27 x;

    public z17(b27 b27Var) {
        this.x = b27Var;
        Context context = b27Var.H;
        this.d = LayoutInflater.from(context);
        this.e = csh.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = csh.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = csh.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = csh.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        this.x.P.values().remove(kg9Var);
    }

    public final void D(int i, View view) {
        z07 z07Var = new z07(i, view.getLayoutParams().height, view, (byte) 1);
        z07Var.setAnimationListener(new df(this, (byte) 2));
        z07Var.setDuration(this.s);
        z07Var.setInterpolator(this.w);
        view.startAnimation(z07Var);
    }

    public final Drawable E(o27 o27Var) {
        Uri uri = o27Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.H.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = o27Var.n;
        return i != 1 ? i != 2 ? o27Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        d27 d27Var;
        b27 b27Var = this.x;
        ArrayList arrayList = b27Var.y;
        arrayList.clear();
        ArrayList arrayList2 = b27Var.w;
        ArrayList arrayList3 = new ArrayList();
        n27 n27Var = b27Var.r.a;
        q27.b();
        for (o27 o27Var : DesugarCollections.unmodifiableList(n27Var.b)) {
            mk4 b = b27Var.r.b(o27Var);
            if (b != null && (d27Var = (d27) b.a) != null && d27Var.d) {
                arrayList3.add(o27Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        f();
    }

    public final void G() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        b27 b27Var = this.x;
        ArrayList arrayList2 = b27Var.x;
        Context context = b27Var.H;
        ArrayList arrayList3 = b27Var.w;
        this.r = new x17(b27Var.r, 1);
        ArrayList arrayList4 = b27Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new x17(b27Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new x17((o27) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                o27 o27Var = (o27) obj2;
                if (!arrayList4.contains(o27Var)) {
                    if (!z2) {
                        b27Var.r.getClass();
                        e27 a = o27.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new x17(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new x17(o27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                o27 o27Var2 = (o27) obj3;
                o27 o27Var3 = b27Var.r;
                if (o27Var3 != o27Var2) {
                    if (!z) {
                        o27Var3.getClass();
                        e27 a2 = o27.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new x17(k, 2));
                        z = true;
                    }
                    arrayList.add(new x17(o27Var2, 4));
                }
            }
        }
        F();
    }

    @Override // of9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // of9
    public final int d(int i) {
        x17 x17Var;
        if (i == 0) {
            x17Var = this.r;
        } else {
            x17Var = (x17) this.c.get(i - 1);
        }
        return x17Var.b;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        mk4 b;
        d27 d27Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (x17) arrayList.get(i - 1)).b;
        boolean z = true;
        x17 x17Var = i == 0 ? this.r : (x17) arrayList.get(i - 1);
        b27 b27Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            b27Var.P.put(((o27) x17Var.a).c, (t17) kg9Var);
            v17 v17Var = (v17) kg9Var;
            View view = v17Var.a;
            b27 b27Var2 = v17Var.B.x;
            if (b27Var2.m0 && DesugarCollections.unmodifiableList(b27Var2.r.v).size() > 1) {
                i2 = v17Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            o27 o27Var = (o27) x17Var.a;
            v17Var.t(o27Var);
            v17Var.z.setText(o27Var.d);
            return;
        }
        if (b2 == 2) {
            ((w17) kg9Var).v.setText(x17Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                vce.a();
                return;
            }
            u17 u17Var = (u17) kg9Var;
            View view2 = u17Var.v;
            o27 o27Var2 = (o27) x17Var.a;
            u17Var.A = o27Var2;
            ImageView imageView = u17Var.w;
            imageView.setVisibility(0);
            u17Var.x.setVisibility(4);
            z17 z17Var = u17Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(z17Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == o27Var2) ? u17Var.z : 1.0f);
            view2.setOnClickListener(new g6(u17Var, (byte) 12));
            imageView.setImageDrawable(z17Var.E(o27Var2));
            u17Var.y.setText(o27Var2.d);
            return;
        }
        b27Var.P.put(((o27) x17Var.a).c, (t17) kg9Var);
        y17 y17Var = (y17) kg9Var;
        float f = y17Var.F;
        g6 g6Var = y17Var.H;
        ImageView imageView2 = y17Var.A;
        View view3 = y17Var.z;
        CheckBox checkBox = y17Var.E;
        o27 o27Var3 = (o27) x17Var.a;
        z17 z17Var2 = y17Var.I;
        b27 b27Var3 = z17Var2.x;
        if (o27Var3 == b27Var3.r && DesugarCollections.unmodifiableList(o27Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(o27Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o27 o27Var4 = (o27) it.next();
                if (!b27Var3.w.contains(o27Var4)) {
                    o27Var3 = o27Var4;
                    break;
                }
            }
        }
        y17Var.t(o27Var3);
        imageView2.setImageDrawable(z17Var2.E(o27Var3));
        y17Var.C.setText(o27Var3.d);
        checkBox.setVisibility(0);
        boolean v = y17Var.v(o27Var3);
        boolean z2 = !b27Var3.y.contains(o27Var3) && (!y17Var.v(o27Var3) || DesugarCollections.unmodifiableList(b27Var3.r.v).size() >= 2) && (!y17Var.v(o27Var3) || ((b = b27Var3.r.b(o27Var3)) != null && ((d27Var = (d27) b.a) == null || d27Var.c)));
        checkBox.setChecked(v);
        y17Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        y17Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = y17Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = y17Var.D;
        if (v && !y17Var.v.e()) {
            i2 = y17Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new v17(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new w17(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new y17(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new u17(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        vce.a();
        return null;
    }
}

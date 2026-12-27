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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x87 extends to9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public v87 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ z87 x;

    public x87(z87 z87Var) {
        this.x = z87Var;
        Context context = z87Var.H;
        this.d = LayoutInflater.from(context);
        this.e = k1h.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = k1h.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = k1h.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = k1h.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        this.x.P.values().remove(pp9Var);
    }

    public final void D(int i, View view) {
        x77 x77Var = new x77(i, view.getLayoutParams().height, view, (byte) 1);
        x77Var.setAnimationListener(new hf(this, (byte) 2));
        x77Var.setDuration(this.s);
        x77Var.setInterpolator(this.w);
        view.startAnimation(x77Var);
    }

    public final Drawable E(l97 l97Var) {
        Uri uri = l97Var.f;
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
        int i = l97Var.n;
        return i != 1 ? i != 2 ? l97Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        b97 b97Var;
        z87 z87Var = this.x;
        ArrayList arrayList = z87Var.y;
        arrayList.clear();
        ArrayList arrayList2 = z87Var.w;
        ArrayList arrayList3 = new ArrayList();
        k97 k97Var = z87Var.r.a;
        n97.b();
        for (l97 l97Var : DesugarCollections.unmodifiableList(k97Var.b)) {
            bl3 b = z87Var.r.b(l97Var);
            if (b != null && (b97Var = (b97) b.b) != null && b97Var.d) {
                arrayList3.add(l97Var);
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
        z87 z87Var = this.x;
        ArrayList arrayList2 = z87Var.x;
        Context context = z87Var.H;
        ArrayList arrayList3 = z87Var.w;
        this.r = new v87(z87Var.r, 1);
        ArrayList arrayList4 = z87Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new v87(z87Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new v87((l97) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l97 l97Var = (l97) obj2;
                if (!arrayList4.contains(l97Var)) {
                    if (!z2) {
                        z87Var.r.getClass();
                        c97 a = l97.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new v87(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new v87(l97Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                l97 l97Var2 = (l97) obj3;
                l97 l97Var3 = z87Var.r;
                if (l97Var3 != l97Var2) {
                    if (!z) {
                        l97Var3.getClass();
                        c97 a2 = l97.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new v87(k, 2));
                        z = true;
                    }
                    arrayList.add(new v87(l97Var2, 4));
                }
            }
        }
        F();
    }

    @Override // to9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // to9
    public final int d(int i) {
        v87 v87Var;
        if (i == 0) {
            v87Var = this.r;
        } else {
            v87Var = (v87) this.c.get(i - 1);
        }
        return v87Var.b;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        bl3 b;
        b97 b97Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (v87) arrayList.get(i - 1)).b;
        boolean z = true;
        v87 v87Var = i == 0 ? this.r : (v87) arrayList.get(i - 1);
        z87 z87Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            z87Var.P.put(((l97) v87Var.a).c, (r87) pp9Var);
            t87 t87Var = (t87) pp9Var;
            View view = t87Var.a;
            z87 z87Var2 = t87Var.B.x;
            if (z87Var2.m0 && DesugarCollections.unmodifiableList(z87Var2.r.v).size() > 1) {
                i2 = t87Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            l97 l97Var = (l97) v87Var.a;
            t87Var.t(l97Var);
            t87Var.z.setText(l97Var.d);
            return;
        }
        if (b2 == 2) {
            ((u87) pp9Var).v.setText(v87Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                dld.a();
                return;
            }
            s87 s87Var = (s87) pp9Var;
            View view2 = s87Var.v;
            l97 l97Var2 = (l97) v87Var.a;
            s87Var.A = l97Var2;
            ImageView imageView = s87Var.w;
            imageView.setVisibility(0);
            s87Var.x.setVisibility(4);
            x87 x87Var = s87Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(x87Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == l97Var2) ? s87Var.z : 1.0f);
            view2.setOnClickListener(new h6(s87Var, (byte) 11));
            imageView.setImageDrawable(x87Var.E(l97Var2));
            s87Var.y.setText(l97Var2.d);
            return;
        }
        z87Var.P.put(((l97) v87Var.a).c, (r87) pp9Var);
        w87 w87Var = (w87) pp9Var;
        float f = w87Var.F;
        h6 h6Var = w87Var.H;
        ImageView imageView2 = w87Var.A;
        View view3 = w87Var.z;
        CheckBox checkBox = w87Var.E;
        l97 l97Var3 = (l97) v87Var.a;
        x87 x87Var2 = w87Var.I;
        z87 z87Var3 = x87Var2.x;
        if (l97Var3 == z87Var3.r && DesugarCollections.unmodifiableList(l97Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(l97Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                l97 l97Var4 = (l97) it.next();
                if (!z87Var3.w.contains(l97Var4)) {
                    l97Var3 = l97Var4;
                    break;
                }
            }
        }
        w87Var.t(l97Var3);
        imageView2.setImageDrawable(x87Var2.E(l97Var3));
        w87Var.C.setText(l97Var3.d);
        checkBox.setVisibility(0);
        boolean v = w87Var.v(l97Var3);
        boolean z2 = !z87Var3.y.contains(l97Var3) && (!w87Var.v(l97Var3) || DesugarCollections.unmodifiableList(z87Var3.r.v).size() >= 2) && (!w87Var.v(l97Var3) || ((b = z87Var3.r.b(l97Var3)) != null && ((b97Var = (b97) b.b) == null || b97Var.c)));
        checkBox.setChecked(v);
        w87Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        w87Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = w87Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = w87Var.D;
        if (v && !w87Var.v.e()) {
            i2 = w87Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new t87(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new u87(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new w87(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new s87(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        dld.a();
        return null;
    }
}

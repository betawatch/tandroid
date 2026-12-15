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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class y17 extends ig9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public w17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ a27 x;

    public y17(a27 a27Var) {
        this.x = a27Var;
        Context context = a27Var.E;
        this.d = LayoutInflater.from(context);
        this.e = t4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = t4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = t4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = t4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        this.x.M.values().remove(eh9Var);
    }

    public final void D(int i, View view) {
        y07 y07Var = new y07(i, view.getLayoutParams().height, view, (byte) 1);
        y07Var.setAnimationListener(new he(this, (byte) 2));
        y07Var.setDuration(this.s);
        y07Var.setInterpolator(this.w);
        view.startAnimation(y07Var);
    }

    public final Drawable E(m27 m27Var) {
        Uri uri = m27Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.E.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = m27Var.n;
        return i != 1 ? i != 2 ? m27Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        c27 c27Var;
        a27 a27Var = this.x;
        ArrayList arrayList = a27Var.y;
        arrayList.clear();
        ArrayList arrayList2 = a27Var.w;
        ArrayList arrayList3 = new ArrayList();
        l27 l27Var = a27Var.r.a;
        o27.b();
        for (m27 m27Var : DesugarCollections.unmodifiableList(l27Var.b)) {
            pd3 b = a27Var.r.b(m27Var);
            if (b != null && (c27Var = (c27) b.b) != null && c27Var.d) {
                arrayList3.add(m27Var);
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
        a27 a27Var = this.x;
        ArrayList arrayList2 = a27Var.x;
        Context context = a27Var.E;
        ArrayList arrayList3 = a27Var.w;
        this.r = new w17(a27Var.r, 1);
        ArrayList arrayList4 = a27Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new w17(a27Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new w17((m27) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                m27 m27Var = (m27) obj2;
                if (!arrayList4.contains(m27Var)) {
                    if (!z2) {
                        a27Var.r.getClass();
                        d27 a = m27.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new w17(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new w17(m27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                m27 m27Var2 = (m27) obj3;
                m27 m27Var3 = a27Var.r;
                if (m27Var3 != m27Var2) {
                    if (!z) {
                        m27Var3.getClass();
                        d27 a2 = m27.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new w17(k, 2));
                        z = true;
                    }
                    arrayList.add(new w17(m27Var2, 4));
                }
            }
        }
        F();
    }

    @Override // ig9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // ig9
    public final int d(int i) {
        w17 w17Var;
        if (i == 0) {
            w17Var = this.r;
        } else {
            w17Var = (w17) this.c.get(i - 1);
        }
        return w17Var.b;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        pd3 b;
        c27 c27Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (w17) arrayList.get(i - 1)).b;
        boolean z = true;
        w17 w17Var = i == 0 ? this.r : (w17) arrayList.get(i - 1);
        a27 a27Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            a27Var.M.put(((m27) w17Var.a).c, (s17) eh9Var);
            u17 u17Var = (u17) eh9Var;
            View view = u17Var.a;
            a27 a27Var2 = u17Var.B.x;
            if (a27Var2.j0 && DesugarCollections.unmodifiableList(a27Var2.r.v).size() > 1) {
                i2 = u17Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            m27 m27Var = (m27) w17Var.a;
            u17Var.t(m27Var);
            u17Var.z.setText(m27Var.d);
            return;
        }
        if (b2 == 2) {
            ((v17) eh9Var).v.setText(w17Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                prb.a();
                return;
            }
            t17 t17Var = (t17) eh9Var;
            View view2 = t17Var.v;
            m27 m27Var2 = (m27) w17Var.a;
            t17Var.A = m27Var2;
            ImageView imageView = t17Var.w;
            imageView.setVisibility(0);
            t17Var.x.setVisibility(4);
            y17 y17Var = t17Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(y17Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == m27Var2) ? t17Var.z : 1.0f);
            view2.setOnClickListener(new h6(t17Var, (byte) 11));
            imageView.setImageDrawable(y17Var.E(m27Var2));
            t17Var.y.setText(m27Var2.d);
            return;
        }
        a27Var.M.put(((m27) w17Var.a).c, (s17) eh9Var);
        x17 x17Var = (x17) eh9Var;
        float f = x17Var.F;
        h6 h6Var = x17Var.H;
        ImageView imageView2 = x17Var.A;
        View view3 = x17Var.z;
        CheckBox checkBox = x17Var.E;
        m27 m27Var3 = (m27) w17Var.a;
        y17 y17Var2 = x17Var.I;
        a27 a27Var3 = y17Var2.x;
        if (m27Var3 == a27Var3.r && DesugarCollections.unmodifiableList(m27Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(m27Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m27 m27Var4 = (m27) it.next();
                if (!a27Var3.w.contains(m27Var4)) {
                    m27Var3 = m27Var4;
                    break;
                }
            }
        }
        x17Var.t(m27Var3);
        imageView2.setImageDrawable(y17Var2.E(m27Var3));
        x17Var.C.setText(m27Var3.d);
        checkBox.setVisibility(0);
        boolean v = x17Var.v(m27Var3);
        boolean z2 = !a27Var3.y.contains(m27Var3) && (!x17Var.v(m27Var3) || DesugarCollections.unmodifiableList(a27Var3.r.v).size() >= 2) && (!x17Var.v(m27Var3) || ((b = a27Var3.r.b(m27Var3)) != null && ((c27Var = (c27) b.b) == null || c27Var.c)));
        checkBox.setChecked(v);
        x17Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        x17Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = x17Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = x17Var.D;
        if (v && !x17Var.v.e()) {
            i2 = x17Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new u17(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new v17(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new x17(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new t17(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        prb.a();
        return null;
    }
}

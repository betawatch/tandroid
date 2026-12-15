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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z17 extends jg9 {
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
        Context context = b27Var.E;
        this.d = LayoutInflater.from(context);
        this.e = v4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = v4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = v4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = v4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        this.x.M.values().remove(fh9Var);
    }

    public final void D(int i, View view) {
        z07 z07Var = new z07(i, view.getLayoutParams().height, view, (byte) 1);
        z07Var.setAnimationListener(new he(this, (byte) 2));
        z07Var.setDuration(this.s);
        z07Var.setInterpolator(this.w);
        view.startAnimation(z07Var);
    }

    public final Drawable E(n27 n27Var) {
        Uri uri = n27Var.f;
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
        int i = n27Var.n;
        return i != 1 ? i != 2 ? n27Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        d27 d27Var;
        b27 b27Var = this.x;
        ArrayList arrayList = b27Var.y;
        arrayList.clear();
        ArrayList arrayList2 = b27Var.w;
        ArrayList arrayList3 = new ArrayList();
        m27 m27Var = b27Var.r.a;
        p27.b();
        for (n27 n27Var : DesugarCollections.unmodifiableList(m27Var.b)) {
            pd3 b = b27Var.r.b(n27Var);
            if (b != null && (d27Var = (d27) b.b) != null && d27Var.d) {
                arrayList3.add(n27Var);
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
        Context context = b27Var.E;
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
                arrayList.add(new x17((n27) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                n27 n27Var = (n27) obj2;
                if (!arrayList4.contains(n27Var)) {
                    if (!z2) {
                        b27Var.r.getClass();
                        e27 a = n27.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new x17(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new x17(n27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                n27 n27Var2 = (n27) obj3;
                n27 n27Var3 = b27Var.r;
                if (n27Var3 != n27Var2) {
                    if (!z) {
                        n27Var3.getClass();
                        e27 a2 = n27.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new x17(k, 2));
                        z = true;
                    }
                    arrayList.add(new x17(n27Var2, 4));
                }
            }
        }
        F();
    }

    @Override // jg9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // jg9
    public final int d(int i) {
        x17 x17Var;
        if (i == 0) {
            x17Var = this.r;
        } else {
            x17Var = (x17) this.c.get(i - 1);
        }
        return x17Var.b;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        pd3 b;
        d27 d27Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (x17) arrayList.get(i - 1)).b;
        boolean z = true;
        x17 x17Var = i == 0 ? this.r : (x17) arrayList.get(i - 1);
        b27 b27Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            b27Var.M.put(((n27) x17Var.a).c, (t17) fh9Var);
            v17 v17Var = (v17) fh9Var;
            View view = v17Var.a;
            b27 b27Var2 = v17Var.B.x;
            if (b27Var2.j0 && DesugarCollections.unmodifiableList(b27Var2.r.v).size() > 1) {
                i2 = v17Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            n27 n27Var = (n27) x17Var.a;
            v17Var.t(n27Var);
            v17Var.z.setText(n27Var.d);
            return;
        }
        if (b2 == 2) {
            ((w17) fh9Var).v.setText(x17Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                trb.a();
                return;
            }
            u17 u17Var = (u17) fh9Var;
            View view2 = u17Var.v;
            n27 n27Var2 = (n27) x17Var.a;
            u17Var.A = n27Var2;
            ImageView imageView = u17Var.w;
            imageView.setVisibility(0);
            u17Var.x.setVisibility(4);
            z17 z17Var = u17Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(z17Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == n27Var2) ? u17Var.z : 1.0f);
            view2.setOnClickListener(new h6(u17Var, (byte) 11));
            imageView.setImageDrawable(z17Var.E(n27Var2));
            u17Var.y.setText(n27Var2.d);
            return;
        }
        b27Var.M.put(((n27) x17Var.a).c, (t17) fh9Var);
        y17 y17Var = (y17) fh9Var;
        float f = y17Var.F;
        h6 h6Var = y17Var.H;
        ImageView imageView2 = y17Var.A;
        View view3 = y17Var.z;
        CheckBox checkBox = y17Var.E;
        n27 n27Var3 = (n27) x17Var.a;
        z17 z17Var2 = y17Var.I;
        b27 b27Var3 = z17Var2.x;
        if (n27Var3 == b27Var3.r && DesugarCollections.unmodifiableList(n27Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(n27Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n27 n27Var4 = (n27) it.next();
                if (!b27Var3.w.contains(n27Var4)) {
                    n27Var3 = n27Var4;
                    break;
                }
            }
        }
        y17Var.t(n27Var3);
        imageView2.setImageDrawable(z17Var2.E(n27Var3));
        y17Var.C.setText(n27Var3.d);
        checkBox.setVisibility(0);
        boolean v = y17Var.v(n27Var3);
        boolean z2 = !b27Var3.y.contains(n27Var3) && (!y17Var.v(n27Var3) || DesugarCollections.unmodifiableList(b27Var3.r.v).size() >= 2) && (!y17Var.v(n27Var3) || ((b = b27Var3.r.b(n27Var3)) != null && ((d27Var = (d27) b.b) == null || d27Var.c)));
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
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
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

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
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
        trb.a();
        return null;
    }
}

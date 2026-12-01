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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yy6 extends bc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public wy6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ az6 x;

    public yy6(az6 az6Var) {
        this.x = az6Var;
        Context context = az6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = kze.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = kze.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = kze.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = kze.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        this.x.M.values().remove(yc9Var);
    }

    public final void D(int i, View view) {
        yx6 yx6Var = new yx6(i, view.getLayoutParams().height, view, (byte) 1);
        yx6Var.setAnimationListener(new ld(this, (byte) 2));
        yx6Var.setDuration(this.s);
        yx6Var.setInterpolator(this.w);
        view.startAnimation(yx6Var);
    }

    public final Drawable E(nz6 nz6Var) {
        Uri uri = nz6Var.f;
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
        int i = nz6Var.n;
        return i != 1 ? i != 2 ? nz6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        cz6 cz6Var;
        az6 az6Var = this.x;
        ArrayList arrayList = az6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = az6Var.w;
        ArrayList arrayList3 = new ArrayList();
        mz6 mz6Var = az6Var.r.a;
        pz6.b();
        for (nz6 nz6Var : DesugarCollections.unmodifiableList(mz6Var.b)) {
            tq3 b = az6Var.r.b(nz6Var);
            if (b != null && (cz6Var = (cz6) b.a) != null && cz6Var.d) {
                arrayList3.add(nz6Var);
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
        az6 az6Var = this.x;
        ArrayList arrayList2 = az6Var.x;
        Context context = az6Var.E;
        ArrayList arrayList3 = az6Var.w;
        this.r = new wy6(az6Var.r, 1);
        ArrayList arrayList4 = az6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new wy6(az6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new wy6((nz6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                nz6 nz6Var = (nz6) obj2;
                if (!arrayList4.contains(nz6Var)) {
                    if (!z2) {
                        az6Var.r.getClass();
                        dz6 a = nz6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new wy6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new wy6(nz6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                nz6 nz6Var2 = (nz6) obj3;
                nz6 nz6Var3 = az6Var.r;
                if (nz6Var3 != nz6Var2) {
                    if (!z) {
                        nz6Var3.getClass();
                        dz6 a2 = nz6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new wy6(k, 2));
                        z = true;
                    }
                    arrayList.add(new wy6(nz6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // bc9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // bc9
    public final int d(int i) {
        wy6 wy6Var;
        if (i == 0) {
            wy6Var = this.r;
        } else {
            wy6Var = (wy6) this.c.get(i - 1);
        }
        return wy6Var.b;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        tq3 b;
        cz6 cz6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (wy6) arrayList.get(i - 1)).b;
        boolean z = true;
        wy6 wy6Var = i == 0 ? this.r : (wy6) arrayList.get(i - 1);
        az6 az6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            az6Var.M.put(((nz6) wy6Var.a).c, (sy6) yc9Var);
            uy6 uy6Var = (uy6) yc9Var;
            View view = uy6Var.a;
            az6 az6Var2 = uy6Var.B.x;
            if (az6Var2.j0 && DesugarCollections.unmodifiableList(az6Var2.r.v).size() > 1) {
                i2 = uy6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            nz6 nz6Var = (nz6) wy6Var.a;
            uy6Var.t(nz6Var);
            uy6Var.z.setText(nz6Var.d);
            return;
        }
        if (b2 == 2) {
            ((vy6) yc9Var).v.setText(wy6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                qmb.c();
                return;
            }
            ty6 ty6Var = (ty6) yc9Var;
            View view2 = ty6Var.v;
            nz6 nz6Var2 = (nz6) wy6Var.a;
            ty6Var.A = nz6Var2;
            ImageView imageView = ty6Var.w;
            imageView.setVisibility(0);
            ty6Var.x.setVisibility(4);
            yy6 yy6Var = ty6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(yy6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == nz6Var2) ? ty6Var.z : 1.0f);
            view2.setOnClickListener(new g6(ty6Var, (byte) 11));
            imageView.setImageDrawable(yy6Var.E(nz6Var2));
            ty6Var.y.setText(nz6Var2.d);
            return;
        }
        az6Var.M.put(((nz6) wy6Var.a).c, (sy6) yc9Var);
        xy6 xy6Var = (xy6) yc9Var;
        float f = xy6Var.F;
        g6 g6Var = xy6Var.H;
        ImageView imageView2 = xy6Var.A;
        View view3 = xy6Var.z;
        CheckBox checkBox = xy6Var.E;
        nz6 nz6Var3 = (nz6) wy6Var.a;
        yy6 yy6Var2 = xy6Var.I;
        az6 az6Var3 = yy6Var2.x;
        if (nz6Var3 == az6Var3.r && DesugarCollections.unmodifiableList(nz6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(nz6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                nz6 nz6Var4 = (nz6) it.next();
                if (!az6Var3.w.contains(nz6Var4)) {
                    nz6Var3 = nz6Var4;
                    break;
                }
            }
        }
        xy6Var.t(nz6Var3);
        imageView2.setImageDrawable(yy6Var2.E(nz6Var3));
        xy6Var.C.setText(nz6Var3.d);
        checkBox.setVisibility(0);
        boolean v = xy6Var.v(nz6Var3);
        boolean z2 = !az6Var3.y.contains(nz6Var3) && (!xy6Var.v(nz6Var3) || DesugarCollections.unmodifiableList(az6Var3.r.v).size() >= 2) && (!xy6Var.v(nz6Var3) || ((b = az6Var3.r.b(nz6Var3)) != null && ((cz6Var = (cz6) b.a) == null || cz6Var.c)));
        checkBox.setChecked(v);
        xy6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        xy6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = xy6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = xy6Var.D;
        if (v && !xy6Var.v.e()) {
            i2 = xy6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new uy6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new vy6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new xy6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new ty6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        qmb.c();
        return null;
    }
}

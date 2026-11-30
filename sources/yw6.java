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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yw6 extends r99 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public ww6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ ax6 x;

    public yw6(ax6 ax6Var) {
        this.x = ax6Var;
        Context context = ax6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = kwe.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = kwe.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = kwe.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = kwe.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // r99
    public final void A(na9 na9Var) {
        this.x.M.values().remove(na9Var);
    }

    public final void D(int i, View view) {
        yv6 yv6Var = new yv6(i, view.getLayoutParams().height, view, (byte) 1);
        yv6Var.setAnimationListener(new ld(this, (byte) 2));
        yv6Var.setDuration(this.s);
        yv6Var.setInterpolator(this.w);
        view.startAnimation(yv6Var);
    }

    public final Drawable E(nx6 nx6Var) {
        Uri uri = nx6Var.f;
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
        int i = nx6Var.n;
        return i != 1 ? i != 2 ? nx6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        cx6 cx6Var;
        ax6 ax6Var = this.x;
        ArrayList arrayList = ax6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = ax6Var.w;
        ArrayList arrayList3 = new ArrayList();
        mx6 mx6Var = ax6Var.r.a;
        px6.b();
        for (nx6 nx6Var : DesugarCollections.unmodifiableList(mx6Var.b)) {
            e44 b = ax6Var.r.b(nx6Var);
            if (b != null && (cx6Var = (cx6) b.b) != null && cx6Var.d) {
                arrayList3.add(nx6Var);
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
        ax6 ax6Var = this.x;
        ArrayList arrayList2 = ax6Var.x;
        Context context = ax6Var.E;
        ArrayList arrayList3 = ax6Var.w;
        this.r = new ww6(ax6Var.r, 1);
        ArrayList arrayList4 = ax6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new ww6(ax6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new ww6((nx6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                nx6 nx6Var = (nx6) obj2;
                if (!arrayList4.contains(nx6Var)) {
                    if (!z2) {
                        ax6Var.r.getClass();
                        dx6 a = nx6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new ww6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new ww6(nx6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                nx6 nx6Var2 = (nx6) obj3;
                nx6 nx6Var3 = ax6Var.r;
                if (nx6Var3 != nx6Var2) {
                    if (!z) {
                        nx6Var3.getClass();
                        dx6 a2 = nx6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new ww6(k, 2));
                        z = true;
                    }
                    arrayList.add(new ww6(nx6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // r99
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // r99
    public final int d(int i) {
        ww6 ww6Var;
        if (i == 0) {
            ww6Var = this.r;
        } else {
            ww6Var = (ww6) this.c.get(i - 1);
        }
        return ww6Var.b;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        e44 b;
        cx6 cx6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (ww6) arrayList.get(i - 1)).b;
        boolean z = true;
        ww6 ww6Var = i == 0 ? this.r : (ww6) arrayList.get(i - 1);
        ax6 ax6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            ax6Var.M.put(((nx6) ww6Var.a).c, (sw6) na9Var);
            uw6 uw6Var = (uw6) na9Var;
            View view = uw6Var.a;
            ax6 ax6Var2 = uw6Var.B.x;
            if (ax6Var2.j0 && DesugarCollections.unmodifiableList(ax6Var2.r.v).size() > 1) {
                i2 = uw6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            nx6 nx6Var = (nx6) ww6Var.a;
            uw6Var.t(nx6Var);
            uw6Var.z.setText(nx6Var.d);
            return;
        }
        if (b2 == 2) {
            ((vw6) na9Var).v.setText(ww6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                wtb.g();
                return;
            }
            tw6 tw6Var = (tw6) na9Var;
            View view2 = tw6Var.v;
            nx6 nx6Var2 = (nx6) ww6Var.a;
            tw6Var.A = nx6Var2;
            ImageView imageView = tw6Var.w;
            imageView.setVisibility(0);
            tw6Var.x.setVisibility(4);
            yw6 yw6Var = tw6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(yw6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == nx6Var2) ? tw6Var.z : 1.0f);
            view2.setOnClickListener(new g6(tw6Var, (byte) 11));
            imageView.setImageDrawable(yw6Var.E(nx6Var2));
            tw6Var.y.setText(nx6Var2.d);
            return;
        }
        ax6Var.M.put(((nx6) ww6Var.a).c, (sw6) na9Var);
        xw6 xw6Var = (xw6) na9Var;
        float f = xw6Var.F;
        g6 g6Var = xw6Var.H;
        ImageView imageView2 = xw6Var.A;
        View view3 = xw6Var.z;
        CheckBox checkBox = xw6Var.E;
        nx6 nx6Var3 = (nx6) ww6Var.a;
        yw6 yw6Var2 = xw6Var.I;
        ax6 ax6Var3 = yw6Var2.x;
        if (nx6Var3 == ax6Var3.r && DesugarCollections.unmodifiableList(nx6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(nx6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                nx6 nx6Var4 = (nx6) it.next();
                if (!ax6Var3.w.contains(nx6Var4)) {
                    nx6Var3 = nx6Var4;
                    break;
                }
            }
        }
        xw6Var.t(nx6Var3);
        imageView2.setImageDrawable(yw6Var2.E(nx6Var3));
        xw6Var.C.setText(nx6Var3.d);
        checkBox.setVisibility(0);
        boolean v = xw6Var.v(nx6Var3);
        boolean z2 = !ax6Var3.y.contains(nx6Var3) && (!xw6Var.v(nx6Var3) || DesugarCollections.unmodifiableList(ax6Var3.r.v).size() >= 2) && (!xw6Var.v(nx6Var3) || ((b = ax6Var3.r.b(nx6Var3)) != null && ((cx6Var = (cx6) b.b) == null || cx6Var.c)));
        checkBox.setChecked(v);
        xw6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        xw6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = xw6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = xw6Var.D;
        if (v && !xw6Var.v.e()) {
            i2 = xw6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new uw6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new vw6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new xw6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new tw6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        wtb.g();
        return null;
    }
}

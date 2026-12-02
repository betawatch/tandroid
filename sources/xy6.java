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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xy6 extends cc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public vy6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ zy6 x;

    public xy6(zy6 zy6Var) {
        this.x = zy6Var;
        Context context = zy6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = lze.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = lze.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = lze.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = lze.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        this.x.M.values().remove(zc9Var);
    }

    public final void D(int i, View view) {
        xx6 xx6Var = new xx6(i, view.getLayoutParams().height, view, (byte) 1);
        xx6Var.setAnimationListener(new ld(this, (byte) 2));
        xx6Var.setDuration(this.s);
        xx6Var.setInterpolator(this.w);
        view.startAnimation(xx6Var);
    }

    public final Drawable E(mz6 mz6Var) {
        Uri uri = mz6Var.f;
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
        int i = mz6Var.n;
        return i != 1 ? i != 2 ? mz6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        bz6 bz6Var;
        zy6 zy6Var = this.x;
        ArrayList arrayList = zy6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = zy6Var.w;
        ArrayList arrayList3 = new ArrayList();
        lz6 lz6Var = zy6Var.r.a;
        oz6.b();
        for (mz6 mz6Var : DesugarCollections.unmodifiableList(lz6Var.b)) {
            sq3 b = zy6Var.r.b(mz6Var);
            if (b != null && (bz6Var = (bz6) b.a) != null && bz6Var.d) {
                arrayList3.add(mz6Var);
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
        zy6 zy6Var = this.x;
        ArrayList arrayList2 = zy6Var.x;
        Context context = zy6Var.E;
        ArrayList arrayList3 = zy6Var.w;
        this.r = new vy6(zy6Var.r, 1);
        ArrayList arrayList4 = zy6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new vy6(zy6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new vy6((mz6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                mz6 mz6Var = (mz6) obj2;
                if (!arrayList4.contains(mz6Var)) {
                    if (!z2) {
                        zy6Var.r.getClass();
                        cz6 a = mz6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new vy6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new vy6(mz6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                mz6 mz6Var2 = (mz6) obj3;
                mz6 mz6Var3 = zy6Var.r;
                if (mz6Var3 != mz6Var2) {
                    if (!z) {
                        mz6Var3.getClass();
                        cz6 a2 = mz6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new vy6(k, 2));
                        z = true;
                    }
                    arrayList.add(new vy6(mz6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // cc9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // cc9
    public final int d(int i) {
        vy6 vy6Var;
        if (i == 0) {
            vy6Var = this.r;
        } else {
            vy6Var = (vy6) this.c.get(i - 1);
        }
        return vy6Var.b;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        sq3 b;
        bz6 bz6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (vy6) arrayList.get(i - 1)).b;
        boolean z = true;
        vy6 vy6Var = i == 0 ? this.r : (vy6) arrayList.get(i - 1);
        zy6 zy6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            zy6Var.M.put(((mz6) vy6Var.a).c, (ry6) zc9Var);
            ty6 ty6Var = (ty6) zc9Var;
            View view = ty6Var.a;
            zy6 zy6Var2 = ty6Var.B.x;
            if (zy6Var2.j0 && DesugarCollections.unmodifiableList(zy6Var2.r.v).size() > 1) {
                i2 = ty6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            mz6 mz6Var = (mz6) vy6Var.a;
            ty6Var.t(mz6Var);
            ty6Var.z.setText(mz6Var.d);
            return;
        }
        if (b2 == 2) {
            ((uy6) zc9Var).v.setText(vy6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                rmb.c();
                return;
            }
            sy6 sy6Var = (sy6) zc9Var;
            View view2 = sy6Var.v;
            mz6 mz6Var2 = (mz6) vy6Var.a;
            sy6Var.A = mz6Var2;
            ImageView imageView = sy6Var.w;
            imageView.setVisibility(0);
            sy6Var.x.setVisibility(4);
            xy6 xy6Var = sy6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(xy6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == mz6Var2) ? sy6Var.z : 1.0f);
            view2.setOnClickListener(new g6(sy6Var, (byte) 11));
            imageView.setImageDrawable(xy6Var.E(mz6Var2));
            sy6Var.y.setText(mz6Var2.d);
            return;
        }
        zy6Var.M.put(((mz6) vy6Var.a).c, (ry6) zc9Var);
        wy6 wy6Var = (wy6) zc9Var;
        float f = wy6Var.F;
        g6 g6Var = wy6Var.H;
        ImageView imageView2 = wy6Var.A;
        View view3 = wy6Var.z;
        CheckBox checkBox = wy6Var.E;
        mz6 mz6Var3 = (mz6) vy6Var.a;
        xy6 xy6Var2 = wy6Var.I;
        zy6 zy6Var3 = xy6Var2.x;
        if (mz6Var3 == zy6Var3.r && DesugarCollections.unmodifiableList(mz6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(mz6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                mz6 mz6Var4 = (mz6) it.next();
                if (!zy6Var3.w.contains(mz6Var4)) {
                    mz6Var3 = mz6Var4;
                    break;
                }
            }
        }
        wy6Var.t(mz6Var3);
        imageView2.setImageDrawable(xy6Var2.E(mz6Var3));
        wy6Var.C.setText(mz6Var3.d);
        checkBox.setVisibility(0);
        boolean v = wy6Var.v(mz6Var3);
        boolean z2 = !zy6Var3.y.contains(mz6Var3) && (!wy6Var.v(mz6Var3) || DesugarCollections.unmodifiableList(zy6Var3.r.v).size() >= 2) && (!wy6Var.v(mz6Var3) || ((b = zy6Var3.r.b(mz6Var3)) != null && ((bz6Var = (bz6) b.a) == null || bz6Var.c)));
        checkBox.setChecked(v);
        wy6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        wy6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = wy6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = wy6Var.D;
        if (v && !wy6Var.v.e()) {
            i2 = wy6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new ty6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new uy6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new wy6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new sy6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        rmb.c();
        return null;
    }
}

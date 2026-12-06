// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yz6 extends ie9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ zz6 r;

    public yz6(zz6 zz6Var) {
        this.r = zz6Var;
        Context context = zz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = d2f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = d2f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = d2f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = d2f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        zz6 zz6Var = this.r;
        arrayList.add(new wz6(zz6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = zz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new wz6((x07) obj));
        }
        f();
    }

    @Override // ie9
    public final int b() {
        return this.c.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((wz6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        wz6 wz6Var = (wz6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((vz6) ef9Var).v.setText(wz6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        xz6 xz6Var = (xz6) ef9Var;
        x07 x07Var = (x07) wz6Var.a;
        View view = xz6Var.v;
        view.setVisibility(0);
        xz6Var.x.setVisibility(4);
        view.setOnClickListener(new df3(xz6Var, x07Var, b));
        xz6Var.y.setText(x07Var.d);
        ImageView imageView = xz6Var.w;
        yz6 yz6Var = xz6Var.z;
        Uri uri = x07Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(yz6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = x07Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? x07Var.e() ? yz6Var.n : yz6Var.e : yz6Var.h : yz6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new xz6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            fpb.b();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        vz6 vz6Var = new vz6(inflate);
        vz6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return vz6Var;
    }
}

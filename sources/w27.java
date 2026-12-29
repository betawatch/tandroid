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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w27 extends gh9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ x27 r;

    public w27(x27 x27Var) {
        this.r = x27Var;
        Context context = x27Var.n;
        this.d = LayoutInflater.from(context);
        this.e = vvh.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = vvh.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = vvh.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = vvh.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        x27 x27Var = this.r;
        arrayList.add(new u27(x27Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = x27Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new u27((v37) obj));
        }
        f();
    }

    @Override // gh9
    public final int b() {
        return this.c.size();
    }

    @Override // gh9
    public final int d(int i) {
        return ((u27) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        u27 u27Var = (u27) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((t27) ci9Var).v.setText(u27Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        v27 v27Var = (v27) ci9Var;
        v37 v37Var = (v37) u27Var.a;
        View view = v27Var.v;
        view.setVisibility(0);
        v27Var.x.setVisibility(4);
        view.setOnClickListener(new tf3(v27Var, v37Var, b));
        v27Var.y.setText(v37Var.d);
        ImageView imageView = v27Var.w;
        w27 w27Var = v27Var.z;
        Uri uri = v37Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(w27Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = v37Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? v37Var.e() ? w27Var.n : w27Var.e : w27Var.h : w27Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new v27(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            rfe.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        t27 t27Var = new t27(inflate);
        t27Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return t27Var;
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z77 extends un9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ a87 r;

    public z77(a87 a87Var) {
        this.r = a87Var;
        Context context = a87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = wzg.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = wzg.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = wzg.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = wzg.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        a87 a87Var = this.r;
        arrayList.add(new x77(a87Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = a87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new x77((x87) obj));
        }
        f();
    }

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((x77) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        x77 x77Var = (x77) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((w77) qo9Var).v.setText(x77Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        y77 y77Var = (y77) qo9Var;
        x87 x87Var = (x87) x77Var.a;
        View view = y77Var.v;
        view.setVisibility(0);
        y77Var.x.setVisibility(4);
        view.setOnClickListener(new mi3(y77Var, x87Var, b));
        y77Var.y.setText(x87Var.d);
        ImageView imageView = y77Var.w;
        z77 z77Var = y77Var.z;
        Uri uri = x87Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(z77Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = x87Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? x87Var.e() ? z77Var.n : z77Var.e : z77Var.h : z77Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new y77(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            ujd.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        w77 w77Var = new w77(inflate);
        w77Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return w77Var;
    }
}

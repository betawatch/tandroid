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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zy6 extends vb9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ az6 r;

    public zy6(az6 az6Var) {
        this.r = az6Var;
        Context context = az6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = v3i.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = v3i.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = v3i.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = v3i.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        az6 az6Var = this.r;
        arrayList.add(new xy6(az6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = az6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new xy6((xz6) obj));
        }
        f();
    }

    @Override // vb9
    public final int b() {
        return this.c.size();
    }

    @Override // vb9
    public final int d(int i) {
        return ((xy6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        xy6 xy6Var = (xy6) this.c.get(i);
        if (d == 1) {
            ((wy6) rc9Var).v.setText(xy6Var.a.toString());
            return;
        }
        byte b = 2;
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        yy6 yy6Var = (yy6) rc9Var;
        xz6 xz6Var = (xz6) xy6Var.a;
        View view = yy6Var.v;
        view.setVisibility(0);
        yy6Var.x.setVisibility(4);
        view.setOnClickListener(new ce3(yy6Var, xz6Var, b));
        yy6Var.y.setText(xz6Var.d);
        ImageView imageView = yy6Var.w;
        zy6 zy6Var = yy6Var.z;
        Uri uri = xz6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(zy6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = xz6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? xz6Var.e() ? zy6Var.n : zy6Var.e : zy6Var.h : zy6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new yy6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            une.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        wy6 wy6Var = new wy6(inflate);
        wy6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return wy6Var;
    }
}

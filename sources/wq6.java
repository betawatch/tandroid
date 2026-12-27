// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wq6 extends db4 {
    public TL_stories.MediaArea A0;
    public final oq6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public TLRPC.MessageMedia z0;

    public wq6(Context context, PointF pointF, int i, TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea, float f, int i2) {
        super(context, pointF);
        oq6 oq6Var = new oq6(context, f);
        this.v0 = oq6Var;
        oq6Var.setMaxWidth(i2);
        r(i, messageMedia, mediaArea);
        oq6Var.e(0, this.x0);
        addView(oq6Var, tzg.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    public static String q(double d) {
        double abs = Math.abs(d);
        double floor = Math.floor(abs);
        String j = ayb.j(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(j);
        sb.append(floor2 <= 0.0d ? "0" : "");
        sb.append(floor2 < 10.0d ? "0" : "");
        String j2 = ayb.j(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(j2);
        sb2.append(floor3 <= 0.0d ? "0" : "");
        sb2.append(floor3 < 10.0d ? "0" : "");
        return ayb.j(sb2, (int) floor3, "\"");
    }

    @Override // db4
    public final cb4 a() {
        return new vq6(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // db4
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // db4
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new mn9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = de9.u(M, 2.0f, getPositionX(), scaleX);
        return new mn9(u, de9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // db4
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // db4
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // db4
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // db4
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public final void r(int i, TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        String str;
        this.z0 = messageMedia;
        this.A0 = mediaArea;
        String str2 = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            StringBuilder sb = new StringBuilder(q(d));
            sb.append(d > 0.0d ? "N" : "S");
            sb.append(" ");
            sb.append(q(d2));
            sb.append(d2 > 0.0d ? "E" : "W");
            str = sb.toString();
        } else if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
            String upperCase = messageMedia.title.toUpperCase();
            str2 = ((TLRPC.TL_messageMediaVenue) messageMedia).emoji;
            str = upperCase;
        } else {
            str = "";
        }
        oq6 oq6Var = this.v0;
        oq6Var.d(i, str2);
        oq6Var.setText(str);
        m();
    }

    public void setColor(int i) {
        this.w0 = true;
        this.x0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}

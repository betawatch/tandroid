// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vh6 extends k64 {
    public final nh6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public TLRPC.MessageMedia w0;
    public TL_stories.MediaArea x0;

    public vh6(Context context, PointF pointF, int i, TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea, float f, int i2) {
        super(context, pointF);
        nh6 nh6Var = new nh6(context, f);
        this.s0 = nh6Var;
        nh6Var.setMaxWidth(i2);
        r(i, messageMedia, mediaArea);
        nh6Var.e(0, this.u0);
        addView(nh6Var, sye.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    public static String q(double d) {
        double abs = Math.abs(d);
        double floor = Math.floor(abs);
        String k = ep9.k(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(k);
        sb.append(floor2 <= 0.0d ? "0" : "");
        sb.append(floor2 < 10.0d ? "0" : "");
        String k2 = ep9.k(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(k2);
        sb2.append(floor3 <= 0.0d ? "0" : "");
        sb2.append(floor3 < 10.0d ? "0" : "");
        return ep9.k(sb2, (int) floor3, "\"");
    }

    @Override // k64
    public final j64 a() {
        return new uh6(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // k64
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // k64
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new jb9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ep9.e(M, 2.0f, getPositionX(), scaleX);
        return new jb9(e, ep9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // k64
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // k64
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // k64
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // k64
    public float getStickyPaddingTop() {
        return this.s0.K;
    }

    public int getType() {
        return this.v0;
    }

    public int getTypesCount() {
        return this.s0.getTypesCount() - (!this.t0 ? 1 : 0);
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
        this.w0 = messageMedia;
        this.x0 = mediaArea;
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
        nh6 nh6Var = this.s0;
        nh6Var.d(i, str2);
        nh6Var.setText(str);
        m();
    }

    public void setColor(int i) {
        this.t0 = true;
        this.u0 = i;
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.v0 = i;
        this.s0.e(i, this.u0);
    }
}

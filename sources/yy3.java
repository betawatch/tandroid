// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yy3 extends ci0 {
    public final p5b s;
    public TLObject w;

    public yy3(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.c.setVisibility(8);
        p5b p5bVar = this.e;
        int i = l8c.v6;
        n9c.W(p5bVar, i, h8cVar);
        p5b p5bVar2 = new p5b(context);
        this.s = p5bVar2;
        p5bVar2.setTextSize(16);
        n9c.W(p5bVar2, i, h8cVar);
        p5bVar2.setGravity(xo6.a0 ? 3 : 5);
        addView(p5bVar2);
        boolean z = xo6.a0;
        p5bVar2.setLayoutParams(mgf.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // ci0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zf4 extends bh5 {
    public final ek r;

    public zf4(Context context, ave aveVar) {
        super(context);
        ek ekVar = new ek(context, true, true, true, (byte) 1);
        this.r = ekVar;
        ekVar.setGravity(md6.a0 ? 3 : 5);
        fwe.U(ekVar, eve.F6, aveVar);
        ekVar.setTextSize(pm.O(15.0f));
        addView(ekVar, f2i.d(-1, 18.0f, (md6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        bai.b(ekVar, 0.04f, 1.2f);
    }
}

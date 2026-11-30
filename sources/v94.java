// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v94 extends lg0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v94(int i, kqb kqbVar, Context context) {
        super(context, kqbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        ce7 s1 = ce7.s1(pdc.t0);
        if (i == 0) {
            arrayList2.add(new t94(R.drawable.msg_stories_order, 20, sc6.M0(2131746660, null), sc6.M0(2131746659, null)));
            arrayList2.add(new t94(R.drawable.msg_stories_stealth, 15, sc6.M0(2131746654, null), sc6.M0(2131746653, null)));
            arrayList2.add(new t94(R.drawable.menu_quality_hd, 25, sc6.M0(2131746658, null), sc6.M0(2131746657, null)));
            arrayList2.add(new t94(R.drawable.msg_stories_views, 16, sc6.M0(2131746652, null), sc6.M0(2131746651, null)));
            arrayList2.add(new t94(R.drawable.msg_stories_timer, 17, sc6.M0(2131746664, null), sc6.M0(2131746663, null)));
            arrayList2.add(new t94(R.drawable.msg_stories_save, 18, sc6.M0(2131746656, null), sc6.M0(2131746655, null)));
            arrayList2.add(new t94(R.drawable.msg_stories_caption, 21, sc6.M0(2131746666, null), sc6.M0(2131746665, null)));
            arrayList2.add(new t94(R.drawable.msg_stories_link, 19, sc6.M0(2131746662, null), sc6.M0(2131746661, null)));
        } else if (i == 1) {
            sparseIntArray = s1.F0;
            arrayList2.add(new t94(R.drawable.menu_premium_location, 29, sc6.M0(2131746774, null), sc6.M0(2131746773, null)));
            arrayList2.add(new t94(R.drawable.menu_premium_clock, 30, sc6.M0(2131746772, null), sc6.M0(2131746771, null)));
            arrayList2.add(new t94(R.drawable.menu_quickreply, 31, sc6.M0(2131746770, null), sc6.M0(2131746769, null)));
            arrayList2.add(new t94(R.drawable.menu_feature_status, 32, sc6.M0(2131746778, null), sc6.M0(2131746777, null)));
            arrayList2.add(new t94(R.drawable.menu_premium_away, 33, sc6.M0(2131746785, null), sc6.M0(2131746784, null)));
            arrayList2.add(new t94(R.drawable.menu_premium_chatbot, 34, sc6.M0(2131746780, null), sc6.M0(2131746779, null)));
            arrayList2.add(new t94(R.drawable.menu_feature_intro, 36, sc6.M0(2131746776, null), sc6.M0(2131746775, null)));
            arrayList2.add(new t94(R.drawable.menu_premium_chatlink, 37, sc6.M0(2131746783, null), sc6.M0(2131746782, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new kz0(sparseIntArray, (byte) 3));
            }
            arrayList.add(new t94(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new t94(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{pqb.w0(null, pqb.Ck, false), pqb.w0(null, pqb.Dk, false), pqb.w0(null, pqb.Ek, false), pqb.w0(null, pqb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new t94(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new t94(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{pqb.w0(null, pqb.Ck, false), pqb.w0(null, pqb.Dk, false), pqb.w0(null, pqb.Ek, false), pqb.w0(null, pqb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zg4 extends hj0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zg4(int i, z6c z6cVar, Context context) {
        super(context, z6cVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        cq7 w1 = cq7.w1(yuc.w0);
        if (i == 0) {
            arrayList2.add(new xg4(R.drawable.msg_stories_order, 20, uo6.M0(2131746505, null), uo6.M0(2131746504, null)));
            arrayList2.add(new xg4(R.drawable.msg_stories_stealth, 15, uo6.M0(2131746499, null), uo6.M0(2131746498, null)));
            arrayList2.add(new xg4(R.drawable.menu_quality_hd, 25, uo6.M0(2131746503, null), uo6.M0(2131746502, null)));
            arrayList2.add(new xg4(R.drawable.msg_stories_views, 16, uo6.M0(2131746497, null), uo6.M0(2131746496, null)));
            arrayList2.add(new xg4(R.drawable.msg_stories_timer, 17, uo6.M0(2131746509, null), uo6.M0(2131746508, null)));
            arrayList2.add(new xg4(R.drawable.msg_stories_save, 18, uo6.M0(2131746501, null), uo6.M0(2131746500, null)));
            arrayList2.add(new xg4(R.drawable.msg_stories_caption, 21, uo6.M0(2131746511, null), uo6.M0(2131746510, null)));
            arrayList2.add(new xg4(R.drawable.msg_stories_link, 19, uo6.M0(2131746507, null), uo6.M0(2131746506, null)));
        } else if (i == 1) {
            sparseIntArray = w1.K0;
            arrayList2.add(new xg4(R.drawable.menu_premium_location, 29, uo6.M0(2131746619, null), uo6.M0(2131746618, null)));
            arrayList2.add(new xg4(R.drawable.menu_premium_clock, 30, uo6.M0(2131746617, null), uo6.M0(2131746616, null)));
            arrayList2.add(new xg4(R.drawable.menu_quickreply, 31, uo6.M0(2131746615, null), uo6.M0(2131746614, null)));
            arrayList2.add(new xg4(R.drawable.menu_feature_status, 32, uo6.M0(2131746623, null), uo6.M0(2131746622, null)));
            arrayList2.add(new xg4(R.drawable.menu_premium_away, 33, uo6.M0(2131746630, null), uo6.M0(2131746629, null)));
            arrayList2.add(new xg4(R.drawable.menu_premium_chatbot, 34, uo6.M0(2131746625, null), uo6.M0(2131746624, null)));
            arrayList2.add(new xg4(R.drawable.menu_feature_intro, 36, uo6.M0(2131746621, null), uo6.M0(2131746620, null)));
            arrayList2.add(new xg4(R.drawable.menu_premium_chatlink, 37, uo6.M0(2131746628, null), uo6.M0(2131746627, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new g21(sparseIntArray, (byte) 5));
            }
            arrayList.add(new xg4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new xg4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{d7c.v0(null, d7c.uk, false), d7c.v0(null, d7c.vk, false), d7c.v0(null, d7c.wk, false), d7c.v0(null, d7c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new xg4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new xg4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{d7c.v0(null, d7c.uk, false), d7c.v0(null, d7c.vk, false), d7c.v0(null, d7c.wk, false), d7c.v0(null, d7c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}

// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class z12 extends t04 {
    public de1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z12(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.j2 = chatActivityEnterView;
    }

    @Override // t04
    public final void F() {
        a22 a22Var = this.j2.R3;
        if (a22Var != null) {
            a22Var.l1();
        }
    }

    @Override // t04
    public final void G() {
        a22 a22Var = this.j2.R3;
        if (a22Var != null) {
            a22Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        yx1 yx1Var = this.j2.H3;
        Utilities.e.b(new jr1(this, uri, cn.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), yx1Var != null && yx1Var.B()), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var == null || yx1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        a27 a27Var = (a27) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            cn.x1(this);
            cn.h3(new x12(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().U1(null, yx1Var, chatActivityEnterView.N4);
            PhotoViewer.r0().p1(arrayList, 0, 2, false, new y12(this, a27Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(oo4 oo4Var, boolean z, int i, int i2) {
        fi7 threadMessage;
        fi7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yx1 yx1Var = chatActivityEnterView.H3;
        fk7 fk7Var = chatActivityEnterView.P0;
        if (fk7Var != null) {
            fk7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        nx1 nx1Var = chatActivityEnterView.N3;
        if (nx1Var != null && yx1Var != null && nx1Var.f) {
            yx1Var.Fc();
            return;
        }
        w26 w26Var = (w26) oo4Var.b;
        boolean hasMimeType = w26Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri b = w26Var.b();
            long j = chatActivityEnterView.I3;
            fi7 fi7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            eqa.S(k5Var, null, null, b, null, "image/gif", j, fi7Var, threadMessage2, null, chatActivityEnterView.N3, z, oo4Var, yx1Var != null ? yx1Var.e7() : null);
        } else {
            Uri b2 = w26Var.b();
            long j2 = chatActivityEnterView.I3;
            fi7 fi7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            eqa.X(k5Var, b2, j2, fi7Var2, threadMessage, oo4Var, null, z, 0, yx1Var != null ? yx1Var.e7() : null);
        }
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.p(null, true, i, i2, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        boolean z = false;
        if (this.j2.e0) {
            return false;
        }
        if (keyEvent.getAction() == 0 && keyEvent.isCtrlPressed() && !keyEvent.isAltPressed()) {
            int i2 = 4;
            if (keyEvent.isShiftPressed()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            i = 8;
                        }
                        i = 0;
                    } else {
                        i = 256;
                    }
                    if (!z) {
                    }
                    if (z) {
                    }
                }
                i = 4;
                if (!z) {
                }
                if (z) {
                }
            } else {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 != 30) {
                    if (keyCode2 != 33) {
                        if (keyCode2 == 37) {
                            i = 2;
                        } else if (keyCode2 != 39) {
                            if (keyCode2 == 49) {
                                i = 16;
                            }
                            i = 0;
                        } else {
                            i = 0;
                            z = true;
                        }
                    }
                    i = 4;
                } else {
                    i = 1;
                }
                if ((!z || i != 0) && getSelectionStart() != getSelectionEnd()) {
                    if (z) {
                        E(null);
                        return true;
                    }
                    if (getText() != null) {
                        int selectionStart = getSelectionStart();
                        int selectionEnd = getSelectionEnd();
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            if (selectionStart > selectionEnd) {
                                selectionEnd = selectionStart;
                                selectionStart = selectionEnd;
                            }
                            if (selectionStart < selectionEnd) {
                                if ((c(selectionStart, selectionEnd) & i) == 0) {
                                    if (i == 4) {
                                        i2 = 49435;
                                    } else if (i == 16384) {
                                        i2 = 32772;
                                    } else if (i == 32768) {
                                        i2 = 16388;
                                    }
                                    b(i2, selectionStart, selectionEnd);
                                    a(i, selectionStart, selectionEnd);
                                    return true;
                                }
                                b(i, selectionStart, selectionEnd);
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final h8c getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null) {
            yx1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if ((chatActivityEnterView.T2 != null) || chatActivityEnterView.o9) {
                v14.b(editorInfo, null);
            } else {
                v14.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return eef.a(onCreateInputConnection, editorInfo, new af1((Object) this, (byte) 15));
        } catch (Throwable th) {
            tk4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // t04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.j2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.q2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a22 a22Var = this.j2.R3;
        if (a22Var != null) {
            a22Var.C();
        }
    }

    @Override // x04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        g76 g76Var;
        w02 w02Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.n();
        }
        vz1 vz1Var = chatActivityEnterView.U0;
        if (vz1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (w02Var = chatActivityEnterView.I0) == null || w02Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (vz1Var.x != z) {
                vz1Var.x = z;
                vz1Var.invalidate();
            }
            if (z || (g76Var = chatActivityEnterView.Q8) == null) {
                return;
            }
            g76Var.v();
            chatActivityEnterView.Q8 = null;
        }
    }

    @Override // t04, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        final byte b = 0;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                de1 de1Var = this.i2;
                if (de1Var == null) {
                    de1Var = new de1(this);
                    this.i2 = de1Var;
                    de1Var.h = new Runnable(this) { // from class: w12
                        public final /* synthetic */ z12 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            z12 z12Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = z12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = z12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                de1Var.i = false;
                de1Var.c = 0;
                de1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.o2(cn.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.v1();
                    return true;
                }
                chatActivityEnterView.g2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                cn.h3(new Runnable(this) { // from class: w12
                    public final /* synthetic */ z12 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        z12 z12Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = z12Var.j2;
                                float f = ChatActivityEnterView.s9;
                                chatActivityEnterView2.p2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = z12Var.j2;
                                chatActivityEnterView3.d4 = false;
                                chatActivityEnterView3.v1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.Y0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = cn.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // x04
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        i6b i6bVar = this.j2.e2;
        if (i6bVar.getForeground() != null) {
            i6bVar.invalidateDrawable(i6bVar.getForeground());
        }
    }
}
